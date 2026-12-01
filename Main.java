import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final LibraryManager library = new LibraryManager();

    public static void main(String[] args) {
        while (true) {
            showDashboard();
            System.out.println("  1. View all resources");
            System.out.println("  2. Add a resource");
            System.out.println("  3. Add a member");
            System.out.println("  4. Borrow a resource");
            System.out.println("  5. Return a resource");
            System.out.println("  6. View overdue resources");
            System.out.println("  7. Resource utilization report");
            System.out.println("  8. View members");
            System.out.println("  0. Exit");
            System.out.println("------------------------------------------------------------");
            int choice = readInt("  Choose an option: ");

            switch (choice) {
                case 1: viewResources(); break;
                case 2: addResource(); break;
                case 3: addMember(); break;
                case 4: borrowResource(); break;
                case 5: returnResource(); break;
                case 6: viewOverdue(); break;
                case 7: utilizationReport(); break;
                case 8: viewMembers(); break;
                case 0:
                    System.out.println("\n  Thank you for using Library Resource Manager!");
                    sc.close();
                    return;
                default: message("Invalid option. Please choose from the menu.");
            }
            pause();
        }
    }

    private static void showDashboard() {
        clearScreen();
        System.out.println("============================================================");
        System.out.println("                 LIBRARY RESOURCE MANAGER");
        System.out.println("                 Simple Java Console Project");
        System.out.println("============================================================");
        System.out.printf("  Total resources : %-8d Available : %-8d Borrowed : %d%n",
                library.getResources().size(), library.getAvailableCount(), library.getBorrowedCount());
        System.out.println("------------------------------------------------------------");
        System.out.println("                         MAIN MENU");
    }

    private static void viewResources() {
        heading("ALL LIBRARY RESOURCES");
        System.out.printf("%-8s %-24s %-22s %-12s %-12s%n",
                "ID", "TITLE", "CATEGORY", "STATUS", "DUE DATE");
        line();
        for (LibraryResource r : library.getResources()) {
            String due = r.getDueDate() == null ? "-" : r.getDueDate().toString();
            System.out.printf("%-8s %-24s %-22s %-12s %-12s%n",
                    r.getResourceId(), shorten(r.getTitle(), 23), shorten(r.getCategory(), 21),
                    r.isAvailable() ? "Available" : "Borrowed", due);
        }
    }

    private static void addResource() {
        heading("ADD A NEW RESOURCE");
        String id = readText("Resource ID: ");
        String title = readText("Title: ");
        String category = readText("Category (e.g. Textbook, E-book, Magazine): ");
        String type = readText("Resource type (BOOK / PERIODICAL / OTHER): ").toUpperCase();

        LibraryResource resource;
        if (type.equals("BOOK")) resource = new BookResource(id, title, category);
        else if (type.equals("PERIODICAL")) resource = new PeriodicalResource(id, title, category);
        else resource = new CustomResource(id, title, category);

        if (library.addResource(resource))
            message("Resource added successfully. New categories can be entered here anytime.");
        else message("That resource ID already exists. Try a different ID.");
    }

    private static void addMember() {
        heading("ADD A MEMBER");
        String id = readText("Member ID: ");
        String name = readText("Member name: ");
        String type = readText("Membership (Student / Faculty): ");
        if (!type.equalsIgnoreCase("Student") && !type.equalsIgnoreCase("Faculty")) {
            message("Please enter Student or Faculty.");
            return;
        }
        if (library.addMember(new Member(id, name, type)))
            message("Member added successfully.");
        else message("That member ID already exists.");
    }

    private static void borrowResource() {
        heading("BORROW A RESOURCE");
        String resourceId = readText("Resource ID: ");
        LibraryResource resource = library.findResource(resourceId);
        if (resource == null) { message("Resource not found."); return; }
        if (!resource.isAvailable()) { message("This resource is already borrowed."); return; }

        String memberId = readText("Member ID: ");
        Member member = library.findMember(memberId);
        if (member == null) { message("Member not found. Add the member first."); return; }

        int days = member.getMembershipType().equalsIgnoreCase("Faculty") ? 30 : 14;
        resource.borrow(memberId, days);
        message("Borrowed successfully. Due date: " + resource.getDueDate()
                + " (" + days + " days)");
    }

    private static void returnResource() {
        heading("RETURN A RESOURCE");
        String id = readText("Resource ID: ");
        LibraryResource resource = library.findResource(id);
        if (resource == null) { message("Resource not found."); return; }
        if (resource.isAvailable()) { message("This resource is not currently borrowed."); return; }

        Member member = library.findMember(resource.getBorrowedBy());
        long overdueDays = resource.getOverdueDays();
        double fine = member == null ? 0 : member.calculateFine(overdueDays);
        resource.returnResource();

        System.out.println("\n  Overdue days : " + overdueDays);
        System.out.printf("  Fine amount  : Rs. %.2f%n", fine);
        message("Resource returned successfully.");
    }

    private static void viewOverdue() {
        heading("OVERDUE RESOURCES");
        boolean found = false;
        for (LibraryResource r : library.getResources()) {
            if (!r.isAvailable() && r.getOverdueDays() > 0) {
                found = true;
                Member m = library.findMember(r.getBorrowedBy());
                double fine = m == null ? 0 : m.calculateFine(r.getOverdueDays());
                System.out.printf("%s | %-22s | Member: %s | Days: %d | Fine: Rs. %.2f%n",
                        r.getResourceId(), shorten(r.getTitle(), 22), r.getBorrowedBy(),
                        r.getOverdueDays(), fine);
            }
        }
        if (!found) System.out.println("  No overdue resources at the moment.");
        System.out.println("\n  Note: Due dates are calculated automatically when a resource is borrowed.");
    }

    private static void utilizationReport() {
        heading("RESOURCE UTILIZATION REPORT");
        int total = library.getResources().size();
        int borrowed = library.getBorrowedCount();
        int available = library.getAvailableCount();
        double percent = total == 0 ? 0 : borrowed * 100.0 / total;
        System.out.println("Total resources     : " + total);
        System.out.println("Currently borrowed  : " + borrowed);
        System.out.println("Currently available : " + available);
        System.out.printf("Utilization         : %.1f%%%n", percent);
        System.out.println("\nCategory-wise count:");
        ArrayList<String> categories = new ArrayList<>();
        for (LibraryResource r : library.getResources()) {
            if (!categories.contains(r.getCategory())) categories.add(r.getCategory());
        }
        for (String category : categories) {
            int count = 0;
            for (LibraryResource r : library.getResources())
                if (r.getCategory().equalsIgnoreCase(category)) count++;
            System.out.printf("  %-25s : %d%n", category, count);
        }
    }

    private static void viewMembers() {
        heading("REGISTERED MEMBERS");
        System.out.printf("%-10s %-22s %-12s %-12s%n", "ID", "NAME", "TYPE", "FINE/DAY");
        line();
        for (Member m : library.getMembers())
            System.out.printf("%-10s %-22s %-12s Rs. %-8.2f%n",
                    m.getMemberId(), shorten(m.getName(), 21), m.getMembershipType(), m.getFinePerDay());
        System.out.println("\n  Student fine: Rs. 2/day | Faculty fine: Rs. 1/day");
    }

    private static int readInt(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Enter a valid number."); }
        }
    }

    private static String readText(String prompt) {
        System.out.print("  " + prompt);
        return sc.nextLine().trim();
    }

    private static void heading(String title) {
        System.out.println("\n============================================================");
        System.out.println("  " + title);
        System.out.println("============================================================");
    }

    private static void line() {
        System.out.println("--------------------------------------------------------------------------");
    }

    private static String shorten(String text, int max) {
        if (text.length() <= max) return text;
        return text.substring(0, max - 3) + "...";
    }

    private static void message(String text) {
        System.out.println("\n  >> " + text);
    }

    private static void pause() {
        System.out.print("\n  Press ENTER to continue...");
        sc.nextLine();
    }

    private static void clearScreen() {
        // ANSI clear works in most modern terminals. If unsupported, the menu still works.
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
