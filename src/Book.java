public class Book {
    private int id;
    private String title;
    private String author;
    private boolean issued;

    // Constructor chaining
    public Book(int id, String title, String author) {
        this(id, title, author, false);
    }

    public Book(int id, String title, String author, boolean issued) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public void setIssued(boolean issued) { this.issued = issued; }

    @Override
    public String toString() {
        return id + " | " + title + " by " + author + (issued ? " [ISSUED]" : " [AVAILABLE]");
    }
}
