
package lab3.homework.model;

public class Member {

    private final int id;
    private final String name;
    private final String role;
    private int borrowedBooks;

    public Member(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.borrowedBooks = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook() {
        borrowedBooks++;
    }

    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
        }
    }
}
