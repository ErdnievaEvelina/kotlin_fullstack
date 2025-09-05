import java.time.LocalDate;
import java.util.*;

public class Library implements LibraryOperation{
    private Map<String, Book> books;
    private Map<String, User> users;
    private List<BorrowTable> borrowHistory;
    private Set<String> genres;

    public Library() {
        books = new HashMap<>();
        users = new HashMap<>();
        borrowHistory = new ArrayList<>();
        genres = new HashSet<>();
    }
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void addBook(Book book) {
       books.put(book.getBookId(),book);
       genres.add(book.getGenre());
    }

    @Override
    public boolean removeBook(String id) {
        Book book = books.get(id);
        if (book != null && book.isAvailability()) {
            books.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public Book findBook(String id) {
        return books.get(id);
    }

    @Override
    public List<Book> searchBooks(String query) {
        List<Book> results = new ArrayList<>();
        String searchQuery = query.toLowerCase();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(searchQuery) ||
                    book.getAuthor().toLowerCase().contains(searchQuery) ||
                    book.getGenre().toLowerCase().contains(searchQuery) ||
                    book.getBookId().toLowerCase().contains(searchQuery)) {
                results.add(book);
            }
        }
        return results;
    }

    @Override
    public void registerUser(User user) {
        users.put(user.getUserId(), user);
    }

    @Override
    public User findUser(String userId) {
        return users.get(userId);
    }

    @Override
    public boolean removeUser(String userId) {
        User user = users.get(userId);
        if (user != null && user.getBorrowedBooks().isEmpty()) {
            users.remove(userId);
            return true;
        }
        return false;
    }

    @Override
    public boolean borrowBook(String userId, String bookId) {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user == null || book == null) return false;
        if (!book.isAvailability()) return false;
        if (!user.canBorrow()) return false;

        book.setAvailability(false);
        user.borrowBook(bookId);

        BorrowTable record = new BorrowTable(userId, bookId, user.getBorrowDays());
        borrowHistory.add(record);

        return true;
    }

    @Override
    public boolean returnBook(String userId, String isbn) {
        User user = users.get(userId);
        Book book = books.get(isbn);

        if (user == null || book == null) return false;
        if (!user.getBorrowedBooks().contains(isbn)) return false;

        book.setAvailability(true);
        user.returnBook(isbn);

        for (BorrowTable record : borrowHistory) {
            if (record.getUserId().equals(userId) &&
                    record.getIsbn().equals(isbn) &&
                    record.getReturnDate() == null) {
                record.setReturnDate(LocalDate.now());
                record.calculateFine(user.getFinePerDay());
                break;
            }
        }
        return true;
    }

    @Override
    public List<BorrowTable> getOverdueBooks() {
        List<BorrowTable> overdue = new ArrayList<>();
        for (BorrowTable record : borrowHistory) {
            if (record.isOverdue()) {
                overdue.add(record);
            }
        }
        return overdue;
    }

    @Override
    public List<BorrowTable> getUserBorrowHistory(String userId) {
        List<BorrowTable> userHistory = new ArrayList<>();
        for (BorrowTable record : borrowHistory) {
            if (record.getUserId().equals(userId)) {
                userHistory.add(record);
            }
        }
        return userHistory;
    }
    public void initialize() {
        addBook(new Book("123", "Effective Java", "Joshua Bloch", "Programming"));
        addBook(new Book("124", "Kotlin in Action", "Dmitry Jemerov", "Programming"));
        addBook(new Book("125", "Building Microservices", "Sam Newman", "Architecture"));
        registerUser(new Student("Eric Num", "S001", "Num@edu.com"));
        registerUser(new Faculty("Dr. Harrison", "F001", "harrison@uni.edu"));
        registerUser(new Guest("John Smith", "G001", "john@email.com"));
    }
}
