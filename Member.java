import java.util.ArrayList;
import java.util.List;

public class Member {
    private int id;
    private String name;
    private String email;
    private List<Integer> borrowedBookIds;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Integer> getBorrowedBookIds() {
        return borrowedBookIds;
    }

    public void addBorrowedBook(int bookId) {
        if (!borrowedBookIds.contains(bookId)) {
            borrowedBookIds.add(bookId);
        }
    }

    public void removeBorrowedBook(int bookId) {
        borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    public int getBorrowedBookCount() {
        return borrowedBookIds.size();
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Email: %s | Books Borrowed: %d",
                id, name, email, borrowedBookIds.size());
    }
}

