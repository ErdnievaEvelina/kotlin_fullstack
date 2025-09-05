public class Book {
    private String bookId;
    private String title;
    private String author;
    private String genre;
    private boolean availability;

    public Book(String bookId, String title, String author,String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre=genre;
        this.availability = true;
    }

    public String getBookId() {return bookId;}

    public String getTitle() { return title;}

    public String getAuthor() { return author;}

    public String getGenre() { return genre;}

    public boolean isAvailability(){ return availability; }

    public void setAvailability(boolean available){ availability=available;}

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", availability=" + availability +
                '}';
    }
}
