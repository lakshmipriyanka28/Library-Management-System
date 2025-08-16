import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        DBConnection.initializeDatabase();
        BookDAO dao = new BookDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Year: ");
                    int year = Integer.parseInt(sc.nextLine());
                    System.out.print("Genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Price: ");
                    double price = Double.parseDouble(sc.nextLine());

                    dao.addBook(new Book(title, author, year, genre, price));
                    break;

                case "2":
                    List<Book> books = dao.getAllBooks();
                    System.out.printf("%-4s %-20s %-15s %-6s %-10s %s%n",
                            "ID", "Title", "Author", "Year", "Genre", "Price");
                    for (Book b : books) {
                        System.out.println(b);
                    }
                    break;

                case "3":
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    List<Book> searchResults = dao.searchBooks(keyword);
                    for (Book b : searchResults) {
                        System.out.println(b);
                    }
                    break;

                case "4":
                    System.out.print("Enter book ID to update: ");
                    int idToUpdate = Integer.parseInt(sc.nextLine());
                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("New Author: ");
                    String newAuthor = sc.nextLine();
                    System.out.print("New Year: ");
                    int newYear = Integer.parseInt(sc.nextLine());
                    System.out.print("New Genre: ");
                    String newGenre = sc.nextLine();
                    System.out.print("New Price: ");
                    double newPrice = Double.parseDouble(sc.nextLine());

                    dao.updateBook(new Book(idToUpdate, newTitle, newAuthor, newYear, newGenre, newPrice));
                    break;

                case "5":
                    System.out.print("Enter book ID to delete: ");
                    int idToDelete = Integer.parseInt(sc.nextLine());
                    dao.deleteBook(idToDelete);
                    break;

                case "6":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
