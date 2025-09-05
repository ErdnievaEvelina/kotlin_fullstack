import java.util.List;

public interface LibraryOperation {
    void addBook(Book book);
    boolean removeBook(String isbn);
    Book findBook(String isbn);
    List<Book> searchBooks(String query);
    void registerUser(User user);
    User findUser(String userId);
    boolean removeUser(String userId);
    boolean borrowBook(String userId, String isbn);
    boolean returnBook(String userId, String isbn);
    List<BorrowTable> getOverdueBooks();
    List<BorrowTable> getUserBorrowHistory(String userId);

}
