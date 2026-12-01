import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class LibraryResource {
    private final String resourceId;
    private final String title;
    private final String category;
    private boolean available = true;
    private String borrowedBy = "";
    private LocalDate dueDate;

    public LibraryResource(String resourceId, String title, String category) {
        this.resourceId = resourceId;
        this.title = title;
        this.category = category;
    }

    public abstract String getResourceType();

    public String getResourceId() { return resourceId; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public String getBorrowedBy() { return borrowedBy; }
    public LocalDate getDueDate() { return dueDate; }

    public void borrow(String memberId, int loanDays) {
        available = false;
        borrowedBy = memberId;
        dueDate = LocalDate.now().plusDays(loanDays);
    }

    public void returnResource() {
        available = true;
        borrowedBy = "";
        dueDate = null;
    }

    public long getOverdueDays() {
        if (available || dueDate == null || !LocalDate.now().isAfter(dueDate)) return 0;
        return ChronoUnit.DAYS.between(dueDate, LocalDate.now());
    }
}
