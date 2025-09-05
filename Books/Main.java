import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Borrower ID: ");
                    int borrowerId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Borrower Name: ");
                    String borrowerName = sc.nextLine();
                    Borrower borrower = library.findBorrower(borrowerId);
                    if (borrower == null) {
                        borrower = new Borrower(borrowerId, borrowerName);
                        library.addBorrower(borrower);
                    }
                    System.out.print("Enter Book ID to Borrow: ");
                    int borrowId = sc.nextInt();
                    library.borrowBook(borrowId, borrower);
                    break;

                case 4:
                    System.out.print("Enter Borrower ID: ");
                    int bId = sc.nextInt(); sc.nextLine();
                    Borrower borrower2 = library.findBorrower(bId);
                    if (borrower2 == null) {
                        System.out.println("❌ Borrower not found.");
                        break;
                    }
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId, borrower2);
                    break;

                case 5:
                    System.out.print("Enter keyword (Title/Author): ");
                    String keyword = sc.nextLine();
                    library.searchBook(keyword);
                    break;

                case 6:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid option, try again.");
            }
        }
    }
}

