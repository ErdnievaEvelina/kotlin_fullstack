import java.util.List;
import java.util.Scanner;

public class ConsoleInterface {
    private Library library;
    private Scanner scanner;

    public ConsoleInterface() {
        library = new Library();
        scanner = new Scanner(System.in);
        library.initialize();
    }
    public void run() {
        System.out.println("=== Система библиотеки===");

        while (true) {
            showMainMenu();
            int choice = getIntInput("Сделайте выбор: ");

            switch (choice) {
                case 1 -> handleBookManagement();
                case 2 -> handleUserManagement();
                case 3 -> handleBorrowingOperations();
                case 4 -> handleSearchOperations();
                case 5 -> handleReports();
                case 0 -> {
                    System.out.println("Пока!");
                    return;
                }
                default -> System.out.println("Неверный выбор. Попробуйте еще раз");
            }
        }
    }
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите правильный номер.");
            }
        }
    }
    private void showMainMenu() {
        System.out.println("=== Меню ===");
        System.out.println("1. Книги");
        System.out.println("2. Пользователи");
        System.out.println("3. Заимствование книг");
        System.out.println("4. Операции описка");
        System.out.println("5. Отчеты");
        System.out.println("0. Выход");
    }
    private void handleBookManagement() {
        System.out.println("\n=== Книги ===");
        System.out.println("1. Добавить книгу");
        System.out.println("2. Удалить книгу");
        System.out.println("3. Показать все книги");
        System.out.println("4. Вернуться в меню");

        int choice = getIntInput("Сделайте выбор: ");

        switch (choice) {
            case 1 -> addBook();
            case 2 -> removeBook();
            case 3 -> viewAllBooks();
            case 4 -> { return; }
            default -> System.out.println("Invalid choice.");
        }
    }
    private void addBook() {
        System.out.print("Ввести Id: ");
        String bookId = scanner.nextLine();
        System.out.print("Ввести Title: ");
        String title = scanner.nextLine();
        System.out.print("Ввести Author: ");
        String author = scanner.nextLine();
        System.out.print("Ввести Genre: ");
        String genre = scanner.nextLine();

        Book book = new Book(bookId, title, author, genre);
        library.addBook(book);
        System.out.println("Книга успешно добавлена!");
    }
    private void removeBook() {
        System.out.print("Введите Id удаляемой книги: ");
        String bookId = scanner.nextLine();

        if (library.removeBook(bookId)) {
            System.out.println("Книга успешно удалена!");
        } else {
            System.out.println("Книга не найдена или взята");
        }
    }
    private void viewAllBooks() {
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("Нет книг в библиотеке.");
        } else {
            System.out.println("\n=== Все книги ===");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }
    private void handleUserManagement() {
        System.out.println("\n=== Пользователи ===");
        System.out.println("1. Регитрация студента");
        System.out.println("2. Регистрация преподавателя");
        System.out.println("3. Регистрация гостя");
        System.out.println("4. Удалить пользователя");
        System.out.println("5. Показать всех пользователей");
        System.out.println("6. Вернуться в меню");

        int choice = getIntInput("Сделайте выбор: ");

        switch (choice) {
            case 1 -> registerUser(Type.STUDENT);
            case 2 -> registerUser(Type.FACULTY);
            case 3 -> registerUser(Type.GUEST);
            case 4 -> removeUser();
            case 5 -> viewAllUsers();
            case 6 -> { return; }
            default -> System.out.println("Неверный выбор.");
        }
    }
    private void registerUser(Type type) {
        System.out.print("Введите userId: ");
        String userId = scanner.nextLine();
        System.out.print("Введите Name: ");
        String name = scanner.nextLine();
        System.out.print("Введите Email: ");
        String email = scanner.nextLine();

        User user = switch (type) {
            case STUDENT -> new Student(name, userId, email);
            case FACULTY -> new Faculty(name, userId, email);
            case GUEST -> new Guest(name, userId, email);
        };

        library.registerUser(user);
        System.out.println(type + " регистрация успешна!");
    }
    private void removeUser() {
        System.out.print("Введите userId для удаления: ");
        String userId = scanner.nextLine();

        if (library.removeUser(userId)) {
            System.out.println("Пользователь успешно удален!");
        } else {
            System.out.println("Пользователь не найден!");
        }
    }

    private void viewAllUsers() {
        List<User> users = library.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("Нет зарегистрированных пользователей.");
        } else {
            System.out.println("\n=== Все пользователи ===");
            for (User user : users) {
                System.out.println(user);
            }
        }
    }
    private void handleBorrowingOperations() {
        System.out.println("\n=== Заимствование книг ===");
        System.out.println("1. Занять книгу");
        System.out.println("2. Вернуть книгу");
        System.out.println("3. Вернуться в меню");

        int choice = getIntInput("Сделайте выбор: ");

        switch (choice) {
            case 1 -> borrowBook();
            case 2 -> returnBook();
            case 3 -> { return; }
            default -> System.out.println("Неверный выбор.");
        }
    }
    private void borrowBook() {
        System.out.print("Введите userID: ");
        String userId = scanner.nextLine();
        System.out.print("Введите  Id книги: ");
        String bookId = scanner.nextLine();

        if (library.borrowBook(userId, bookId)) {
            System.out.println("Книга успешно занята");
        } else {
            System.out.println("Займ не удался! Проверьте лимиты пользователей.");
        }
    }
    private void returnBook() {
        System.out.print("Введите userID: ");
        String userId = scanner.nextLine();
        System.out.print("Введите Id книги: ");
        String bookId = scanner.nextLine();

        if (library.returnBook(userId, bookId)) {
            System.out.println("Книга успешно возвращена!");
        } else {
            System.out.println("Возвращение не удалось! Проверьте id книги и пользователя");
        }
    }
    private void handleSearchOperations() {
        System.out.println("\n=== Операции поиска ===");
        System.out.println("1. Найти книгу");
        System.out.println("2. Найти книгу по его id");
        System.out.println("3. Найти пользователя по его id");
        System.out.println("4. Вернуться в меню");

        int choice = getIntInput("Сделайте выбор: ");

        switch (choice) {
            case 1 -> searchBooks();
            case 2 -> findBookByIsbn();
            case 3 -> findUserById();
            case 4 -> { return; }
            default -> System.out.println("Неверный выбор.");
        }
    }
    private void searchBooks() {
        System.out.print("Введите поисковой параметр: ");
        String query = scanner.nextLine();

        List<Book> results = library.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("КНига не найдена .");
        } else {
            System.out.println("\n=== Результат поиска ===");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }
    private void findBookByIsbn() {
        System.out.print("Введите Id книги: ");
        String bookId = scanner.nextLine();

        Book book = library.findBook(bookId);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Книга не найдена.");
        }
    }
    private void findUserById() {
        System.out.print("Введите userID: ");
        String userId = scanner.nextLine();

        User user = library.findUser(userId);
        if (user != null) {
            System.out.println(user);
        } else {
            System.out.println("Пользователь не найден");
        }
    }
    private void handleReports() {
        System.out.println("\n=== Отчеты ===");
        System.out.println("1. Показать просроченные книги");
        System.out.println("2. Показать занятые книги ");
        System.out.println("3. Вернуться в меню");

        int choice = getIntInput("Сделайте выбор: ");

        switch (choice) {
            case 1 -> viewOverdueBooks();
            case 2 -> viewUserBorrowHistory();
            case 3 -> { return; }
            default -> System.out.println("Неверный выбор.");
        }
    }
    private void viewOverdueBooks() {
        List<BorrowTable> overdue = library.getOverdueBooks();
        if (overdue.isEmpty()) {
            System.out.println("Нет просроченных книг.");
        } else {
            System.out.println("\n=== Простроченные книги ===");
            for (BorrowTable record : overdue) {
                System.out.println(record);
            }
        }
    }
    private void viewUserBorrowHistory() {
        System.out.print("Введите  userID: ");
        String userId = scanner.nextLine();

        List<BorrowTable> history = library.getUserBorrowHistory(userId);
        if (history.isEmpty()) {
            System.out.println("Нет истории заимствование книг у этого пользователя.");
        } else {
            System.out.println("\n=== История заимствования пользователя " + userId + " ===");
            for (BorrowTable record : history) {
                System.out.println(record);
            }
        }
    }
}
