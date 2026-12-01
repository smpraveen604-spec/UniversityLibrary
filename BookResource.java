public class BookResource extends LibraryResource {
    private final String type;

    public BookResource(String id, String title, String category) {
        super(id, title, category);
        this.type = "Book";
    }

    @Override
    public String getResourceType() {
        return type;
    }
}
