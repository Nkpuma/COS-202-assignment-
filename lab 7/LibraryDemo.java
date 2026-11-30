class Book {

    private String title;
    private String author;
    private String isbn;
    private boolean available;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    public String getISBN() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        available = false;
    }

    public void returnBook() {
        available = true;
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Available: " + available);
    }
}

class Library {

    private Book[] books;
    private int count;

    // Constructor
    public Library(int size) {
        books = new Book[size];
        count = 0;
    }

    // Add a book to the library
    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("Library is full.");
        }
    }

    // Borrow a book using ISBN
    public void borrow(String isbn) {

        for (int i = 0; i < count; i++) {

            if (books[i].getISBN().equals(isbn)) {

                if (books[i].isAvailable()) {
                    books[i].borrowBook();
                    System.out.println("Book borrowed successfully.");
                } else {
                    System.out.println("Book is already borrowed.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return a book using ISBN
    public void giveBack(String isbn) {

        for (int i = 0; i < count; i++) {

            if (books[i].getISBN().equals(isbn)) {

                if (!books[i].isAvailable()) {
                    books[i].returnBook();
                    System.out.println("Book returned successfully.");
                } else {
                    System.out.println("Book was not borrowed.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Display all books
    public void displayBooks() {

        for (int i = 0; i < count; i++) {
            books[i].displayBook();
            System.out.println();
        }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {

        Library library = new Library(5);

        Book book1 = new Book(
                "Things Fall Apart",
                "Chinua Achebe",
                "ISBN001"
        );

        Book book2 = new Book(
                "Half of a Yellow Sun",
                "Chimamanda Adichie",
                "ISBN002"
        );

        Book book3 = new Book(
                "Purple Hibiscus",
                "Chimamanda Adichie",
                "ISBN003"
        );

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("Initial Library Collection:");
        library.displayBooks();

        System.out.println("Borrowing ISBN001:");
        library.borrow("ISBN001");

        System.out.println("\nLibrary After Borrowing:");
        library.displayBooks();

        System.out.println("Returning ISBN001:");
        library.giveBack("ISBN001");

        System.out.println("\nLibrary After Returning:");
        library.displayBooks();
    }
}