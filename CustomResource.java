public class CustomResource extends LibraryResource {
    public CustomResource(String id, String title, String category) {
        super(id, title, category);
    }

    @Override
    public String getResourceType() {
        return "Custom";
    }
}
