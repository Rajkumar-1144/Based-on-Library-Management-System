import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private int nextBookId;
    private int nextMemberId;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.nextBookId = 1;
        this.nextMemberId = 1;
    }

    // Book Management Methods
    public void addBook(String title, String author, String isbn) {
        Book book = new Book(nextBookId++, title, author, isbn);
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public boolean removeBook(int bookId) {
        Book book = findBookById(bookId);
        if (book != null) {
            if (!book.isAvailable()) {
                System.out.println("Cannot remove book. It is currently borrowed.");
                return false;
            }
            books.remove(book);
            System.out.println("Book removed successfully.");
            return true;
        }
        System.out.println("Book not found with ID: " + bookId);
        return false;
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public List<Book> searchBooksByTitle(String title) {
        List<Book> results = new ArrayList<>();
        String searchTitle = title.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchTitle)) {
                results.add(book);
            }
        }
        return results;
    }

    public List<Book> searchBooksByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        String searchAuthor = author.toLowerCase();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(searchAuthor)) {
                results.add(book);
            }
        }
        return results;
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n=== All Books ===");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }
        if (availableBooks.isEmpty()) {
            System.out.println("No available books in the library.");
            return;
        }
        System.out.println("\n=== Available Books ===");
        for (Book book : availableBooks) {
            System.out.println(book);
        }
    }

    // Member Management Methods
    public void addMember(String name, String email) {
        // Check if email already exists
        for (Member member : members) {
            if (member.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Member with this email already exists.");
                return;
            }
        }
        Member member = new Member(nextMemberId++, name, email);
        members.add(member);
        System.out.println("Member added successfully: " + member.getName());
    }

    public boolean removeMember(int memberId) {
        Member member = findMemberById(memberId);
        if (member != null) {
            if (member.getBorrowedBookCount() > 0) {
                System.out.println("Cannot remove member. They have borrowed books.");
                return false;
            }
            members.remove(member);
            System.out.println("Member removed successfully.");
            return true;
        }
        System.out.println("Member not found with ID: " + memberId);
        return false;
    }

    public Member findMemberById(int memberId) {
        for (Member member : members) {
            if (member.getId() == memberId) {
                return member;
            }
        }
        return null;
    }

    public List<Member> searchMembersByName(String name) {
        List<Member> results = new ArrayList<>();
        String searchName = name.toLowerCase();
        for (Member member : members) {
            if (member.getName().toLowerCase().contains(searchName)) {
                results.add(member);
            }
        }
        return results;
    }

    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members in the library.");
            return;
        }
        System.out.println("\n=== All Members ===");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    // Book Transaction Methods
    public boolean borrowBook(int bookId, int memberId) {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Book not found with ID: " + bookId);
            return false;
        }

        if (member == null) {
            System.out.println("Member not found with ID: " + memberId);
            return false;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available. It is currently borrowed.");
            return false;
        }

        book.setAvailable(false);
        book.setBorrowedByMemberId(memberId);
        member.addBorrowedBook(bookId);
        System.out.println("Book '" + book.getTitle() + "' borrowed successfully by " + member.getName() + ".");
        return true;
    }

    public boolean returnBook(int bookId) {
        Book book = findBookById(bookId);

        if (book == null) {
            System.out.println("Book not found with ID: " + bookId);
            return false;
        }

        if (book.isAvailable()) {
            System.out.println("This book is already available in the library.");
            return false;
        }

        int memberId = book.getBorrowedByMemberId();
        Member member = findMemberById(memberId);

        if (member != null) {
            member.removeBorrowedBook(bookId);
        }

        book.setAvailable(true);
        book.setBorrowedByMemberId(-1);
        System.out.println("Book '" + book.getTitle() + "' returned successfully.");
        return true;
    }

    public void displayMemberBooks(int memberId) {
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found with ID: " + memberId);
            return;
        }

        List<Integer> bookIds = member.getBorrowedBookIds();
        if (bookIds.isEmpty()) {
            System.out.println("Member " + member.getName() + " has no borrowed books.");
            return;
        }

        System.out.println("\n=== Books borrowed by " + member.getName() + " ===");
        for (int bookId : bookIds) {
            Book book = findBookById(bookId);
            if (book != null) {
                System.out.println(book);
            }
        }
    }

    // Statistics
    public void displayStatistics() {
        int totalBooks = books.size();
        int availableBooks = 0;
        int borrowedBooks = 0;
        int totalMembers = members.size();
        int activeMembers = 0;

        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }

        for (Member member : members) {
            if (member.getBorrowedBookCount() > 0) {
                activeMembers++;
            }
        }

        System.out.println("\n=== Library Statistics ===");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Total Members: " + totalMembers);
        System.out.println("Active Members (with borrowed books): " + activeMembers);
    }
}

