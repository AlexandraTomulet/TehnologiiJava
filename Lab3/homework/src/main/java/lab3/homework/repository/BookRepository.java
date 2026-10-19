
package lab3.homework.repository;

import lab3.homework.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    private final List<Book> books = new ArrayList<>();

    public BookRepository() {
        books.add(new Book(1, "Clean Code"));
        books.add(new Book(2, "Effective Java"));
        books.add(new Book(3, "Design Patterns"));
        books.add(new Book(4, "Spring in Action"));
        books.add(new Book(5, "Domain-Driven Design"));
    }

    public Optional<Book> findById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst();
    }

    public List<Book> findAll() {
        return books;
    }
}
