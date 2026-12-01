import java.util.ArrayList;

public class LibraryManager {
    private final ArrayList<LibraryResource> resources = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();

    public LibraryManager() {
        // Sample data makes the project ready to run and demonstrate.
        members.add(new Member("M101", "Aarav", "Student"));
        members.add(new Member("M102", "Diya", "Faculty"));

        resources.add(new BookResource("R101", "Java Programming", "Textbook"));
        resources.add(new BookResource("R102", "Data Structures", "Reference Book"));
        resources.add(new PeriodicalResource("R103", "Science Monthly", "Magazine"));
        resources.add(new PeriodicalResource("R104", "Research Trends", "Journal"));
        resources.add(new CustomResource("R105", "AI in Education", "Research Publication"));
    }

    public ArrayList<LibraryResource> getResources() { return resources; }
    public ArrayList<Member> getMembers() { return members; }

    public LibraryResource findResource(String id) {
        for (LibraryResource r : resources)
            if (r.getResourceId().equalsIgnoreCase(id)) return r;
        return null;
    }

    public Member findMember(String id) {
        for (Member m : members)
            if (m.getMemberId().equalsIgnoreCase(id)) return m;
        return null;
    }

    public boolean addMember(Member member) {
        if (findMember(member.getMemberId()) != null) return false;
        members.add(member);
        return true;
    }

    public boolean addResource(LibraryResource resource) {
        if (findResource(resource.getResourceId()) != null) return false;
        resources.add(resource);
        return true;
    }

    public int getAvailableCount() {
        int count = 0;
        for (LibraryResource r : resources) if (r.isAvailable()) count++;
        return count;
    }

    public int getBorrowedCount() {
        return resources.size() - getAvailableCount();
    }
}
