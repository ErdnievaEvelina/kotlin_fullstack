import java.time.LocalDate;

public class BorrowTable {
    private String userId;
    private String bookId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    public BorrowTable(String userId, String bookId, int borrowDays) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(borrowDays);
        this.returnDate = null;
        this.fineAmount = 0.0;
    }
    public void calculateFine(double finePerDay) {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long overdueDays = returnDate.toEpochDay() - dueDate.toEpochDay();
            fineAmount = overdueDays * finePerDay;
        }
    }
    public boolean isOverdue() {
        return returnDate == null && LocalDate.now().isAfter(dueDate);
    }
    public String getUserId() { return userId; }
    public String getIsbn() { return bookId; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    @Override
    public String toString() {
        return String.format("Пользователь: %s, bookId: %s, взятый: %s, срок: %s, возвращен: %s, Штраф: $%.2f",
                userId, bookId, borrowDate, dueDate,
                returnDate != null ? returnDate : "Не возвращен",
                fineAmount);
    }
}
