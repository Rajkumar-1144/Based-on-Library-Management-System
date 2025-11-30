import java.util.List;
import java.util.Scanner;

public class LibraryManagementSystem {
    private static Library library;
    private static Scanner scanner;

    public static void main(String[] args) {
        library = new Library();
        scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Library Management System ===");
        System.out.println();

        // Add some sample data
        initializeSampleData();

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    bookManagementMenu();
                    break;
                case 2:
                    memberManagementMenu();
                    break;
                case 3:
                    transactionMenu();
                    break;
                case 4:
                    library.displayStatistics();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Library Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Transactions (Borrow/Return)");
        System.out.println("4. View Statistics");
        System.out.println("5. Exit");
    }

    private static void bookManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== BOOK MANAGEMENT ===");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Search Book by Author");
            System.out.println("5. Display All Books");
            System.out.println("6. Display Available Books");
            System.out.println("7. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    searchBookByTitle();
                    break;
                case 4:
                    searchBookByAuthor();
                    break;
                case 5:
                    library.displayAllBooks();
                    break;
                case 6:
                    library.displayAvailableBooks();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (!back) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private static void memberManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== MEMBER MANAGEMENT ===");
            System.out.println("1. Add Member");
            System.out.println("2. Remove Member");
            System.out.println("3. Search Member by Name");
            System.out.println("4. Display All Members");
            System.out.println("5. View Member's Borrowed Books");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    removeMember();
                    break;
                case 3:
                    searchMemberByName();
                    break;
                case 4:
                    library.displayAllMembers();
                    break;
                case 5:
                    viewMemberBooks();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (!back) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private static void transactionMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== TRANSACTIONS ===");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    borrowBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (!back) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private static void addBook() {
        System.out.println("\n=== Add Book ===");
        String title = getStringInput("Enter book title: ");
        String author = getStringInput("Enter author name: ");
        String isbn = getStringInput("Enter ISBN: ");
        library.addBook(title, author, isbn);
    }

    private static void removeBook() {
        System.out.println("\n=== Remove Book ===");
        int bookId = getIntInput("Enter book ID to remove: ");
        library.removeBook(bookId);
    }

    private static void searchBookByTitle() {
        System.out.println("\n=== Search Book by Title ===");
        String title = getStringInput("Enter book title to search: ");
        List<Book> results = library.searchBooksByTitle(title);
        if (results.isEmpty()) {
            System.out.println("No books found with title: " + title);
        } else {
            System.out.println("\n=== Search Results ===");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void searchBookByAuthor() {
        System.out.println("\n=== Search Book by Author ===");
        String author = getStringInput("Enter author name to search: ");
        List<Book> results = library.searchBooksByAuthor(author);
        if (results.isEmpty()) {
            System.out.println("No books found by author: " + author);
        } else {
            System.out.println("\n=== Search Results ===");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void addMember() {
        System.out.println("\n=== Add Member ===");
        String name = getStringInput("Enter member name: ");
        String email = getStringInput("Enter member email: ");
        library.addMember(name, email);
    }

    private static void removeMember() {
        System.out.println("\n=== Remove Member ===");
        int memberId = getIntInput("Enter member ID to remove: ");
        library.removeMember(memberId);
    }

    private static void searchMemberByName() {
        System.out.println("\n=== Search Member by Name ===");
        String name = getStringInput("Enter member name to search: ");
        List<Member> results = library.searchMembersByName(name);
        if (results.isEmpty()) {
            System.out.println("No members found with name: " + name);
        } else {
            System.out.println("\n=== Search Results ===");
            for (Member member : results) {
                System.out.println(member);
            }
        }
    }

    private static void viewMemberBooks() {
        System.out.println("\n=== View Member's Borrowed Books ===");
        int memberId = getIntInput("Enter member ID: ");
        library.displayMemberBooks(memberId);
    }

    private static void borrowBook() {
        System.out.println("\n=== Borrow Book ===");
        int bookId = getIntInput("Enter book ID: ");
        int memberId = getIntInput("Enter member ID: ");
        library.borrowBook(bookId, memberId);
    }

    private static void returnBook() {
        System.out.println("\n=== Return Book ===");
        int bookId = getIntInput("Enter book ID to return: ");
        library.returnBook(bookId);
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        while (input.isEmpty()) {
            System.out.print("Input cannot be empty. " + prompt);
            input = scanner.nextLine().trim();
        }
        return input;
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }

    private static void initializeSampleData() {
        // Add sample books
        library.addBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5");
        library.addBook("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4");
        library.addBook("1984", "George Orwell", "978-0-452-28423-4");
        library.addBook("Pride and Prejudice", "Jane Austen", "978-0-14-143951-8");
        library.addBook("The Catcher in the Rye", "J.D. Salinger", "978-0-316-76948-0");

        // Add sample members
        library.addMember("John Doe", "john.doe@email.com");
        library.addMember("Jane Smith", "jane.smith@email.com");
        library.addMember("Bob Johnson", "bob.johnson@email.com");

        System.out.println("Sample data initialized successfully!");
    }
}

