public class PeriodicalResource extends LibraryResource {
    private final String type;

    public PeriodicalResource(String id, String title, String category) {
        super(id, title, category);
        this.type = "Periodical";
    }

    @Override
    public String getResourceType() {
        return type;
    }
}
