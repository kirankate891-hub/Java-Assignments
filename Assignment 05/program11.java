// Additional 5: Book Hierarchy
class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }
}

class TextBook extends Book {
    private String subject;
    private int edition;

    public TextBook(String title, String author, double price, String subject, int edition) {
        super(title, author, price);
        this.subject = subject;
        this.edition = edition;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Subject: " + subject + ", Edition: " + edition);
    }
}

class Novel extends Book {
    private String genre;
    private int numberOfChapters;

    public Novel(String title, String author, double price, String genre, int numberOfChapters) {
        super(title, author, price);
        this.genre = genre;
        this.numberOfChapters = numberOfChapters;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Genre: " + genre + ", Chapters: " + numberOfChapters);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book[] books = {
            new TextBook("Core Java", "Cay Horstmann", 650, "Programming", 12),
            new Novel("Shivaji Sawant's Chhava", "Shivaji Sawant", 450, "Historical", 30)
        };
        for (Book b : books) {
            b.display();
            System.out.println("------------------");
        }
    }
}
