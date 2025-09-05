import java.util.ArrayList;
import java.util.List;

public abstract class User {
    protected String name;
    protected String userId;
    protected String email;
    protected List<String> borrowedBooks;
    protected Type type;

    public User(String name, String userId, String email, Type type) {
        this.name = name;
        this.userId = userId;
        this.email = email;
        this.type = type;
        this.borrowedBooks= new ArrayList<>();
    }
    public abstract int getMaxBooks();
    public abstract int getBorrowDays();
    public abstract double getFinePerDay();

    public boolean canBorrow() {
        return borrowedBooks.size() < getMaxBooks();
    }

    public void borrowBook(String isbn) {
        if (canBorrow()) {
            borrowedBooks.add(isbn);
        }
    }
    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }

    public String getUserId() {
        return userId;
    }


    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }


    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", userId='" + userId + '\'' +
                ", email='" + email + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                ", type=" + type +
                '}';
    }
}

