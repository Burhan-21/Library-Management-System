public record Book(int id, String title, String author) {
    private boolean isIssued;

    // Custom constructor to initialize issued state.
    public Book {
        this.isIssued = false;
    }

    public boolean isIssued() { return isIssued; }
    public void issue() { isIssued = true; }
    public void returnBook() { isIssued = false; }

    @Override
    public String toString() {
        return "[%d] %s by %s%s".formatted(id, title, author, isIssued ? " (Issued)" : "");
    }
}
