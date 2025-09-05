import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Borrower> borrowers;

    public Library() {
        books = new ArrayList<>();
        borrowers = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // View Books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("⚠️ No books available.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    // Search Book
    public void searchBook(String keyword) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No book found with keyword: " + keyword);
    }

    // Borrow Book
    public void borrowBook(int bookID, Borrower borrower) {
        for (Book book : books) {
            if (book.getBookID() == bookID) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    borrower.borrowBook(book);
                    System.out.println("✅ Book borrowed successfully!");
                } else {
                    System.out.println("❌ Book is already borrowed.");
                }
                return;
            }
        }
        System.out.println("❌ Book not found.");
    }

    // Return Book
    public void returnBook(int bookID, Borrower borrower) {
        for (Book book : borrower.getBorrowedBooks()) {
            if (book.getBookID() == bookID) {
                book.setAvailable(true);
                borrower.returnBook(book);
                System.out.println("✅ Book returned successfully!");
                return;
            }
        }
        System.out.println("❌ This borrower didn’t borrow that book.");
    }

    // Add Borrower
    public void addBorrower(Borrower borrower) {
        borrowers.add(borrower);
    }

    public Borrower findBorrower(int borrowerID) {
        for (Borrower b : borrowers) {
            if (b.getBorrowerID() == borrowerID) return b;
        }
        return null;
    }
}

