import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private String author;
    private int year;

    public Book(int id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return "ID: " + id + ", Название: " + title + ", Автор: " + author + ", Год: " + year;
    }
}

public class Main {
    private static List<Book> books = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Библиотека ===");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Показать все книги");
            System.out.println("3. Найти книгу по ID");
            System.out.println("4. Удалить книгу");
            System.out.println("5. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите название: ");
                    String title = scanner.nextLine();
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    System.out.print("Введите год: ");
                    int year = scanner.nextInt();
                    addBook(title, author, year);
                    break;

                case 2:
                    getAllBooks();
                    break;

                case 3:
                    System.out.print("Введите ID книги: ");
                    int searchId = scanner.nextInt();
                    getBookById(searchId);
                    break;

                case 4:
                    System.out.print("Введите ID книги для удаления: ");
                    int deleteId = scanner.nextInt();
                    deleteBook(deleteId);
                    break;

                case 5:
                    System.out.println("Выход из программы");
                    return;

                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    public static void addBook(String title, String author, int year) {
        Book book = new Book(nextId++, title, author, year);
        books.add(book);
        System.out.println("Книга добавлена: " + book);
    }

    public static void getAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Библиотека пуста");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public static void getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                System.out.println("Найдена книга: " + book);
                return;
            }
        }
        System.out.println("Книга с ID " + id + " не найдена");
    }

    public static void deleteBook(int id) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getId() == id) {
                iterator.remove();
                System.out.println("Книга с ID " + id + " удалена");
                return;
            }
        }
        System.out.println("Книга с ID " + id + " не найдена");
    }
}
