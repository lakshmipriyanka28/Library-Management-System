public class Book {
    private int id;
    private String title;
    private String author;
    private int year;
    private String genre;
    private double price;

    public Book(int id, String title, String author, int year, String genre, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
        this.price = price;
    }

    public Book(String title, String author, int year, String genre, double price) {
        this(0, title, author, year, genre, price);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-15s %-6d %-10s %.2f",
                id, title, author, year, genre, price);
    }
}

