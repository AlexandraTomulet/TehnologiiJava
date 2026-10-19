
package lab3.homework.service;

import lab3.homework.event.MemberBorrowingThresholdEvent;
import lab3.homework.model.Book;
import lab3.homework.model.Borrowing;
import lab3.homework.model.Member;
import lab3.homework.policy.BorrowingPolicy;
import lab3.homework.repository.BookRepository;
import lab3.homework.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BorrowingService {

    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;
    private final BorrowingPolicy borrowingPolicy;
    private final ApplicationEventPublisher eventPublisher;

    private final List<Borrowing> borrowings = new ArrayList<>();

    @Value("${library.borrowing-alert-threshold:2}")
    private int alertThreshold;

    public BorrowingService(
            MemberRepository memberRepository,
            BookRepository bookRepository,
            BorrowingPolicy borrowingPolicy,
            ApplicationEventPublisher eventPublisher) {

        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
        this.borrowingPolicy = borrowingPolicy;
        this.eventPublisher = eventPublisher;
    }

    public void borrowBook(int memberId, int bookId) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BorrowingException(
                        "Member not found: " + memberId));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BorrowingException(
                        "Book not found: " + bookId));

        // The validation aspect checks availability and borrowing limit.
        book.setAvailable(false);
        member.borrowBook();

        borrowings.add(new Borrowing(member, book));

        System.out.println(member.getName()
                + " borrowed: " + book.getTitle());

        if (member.getBorrowedBooks() > alertThreshold) {
            eventPublisher.publishEvent(
                    new MemberBorrowingThresholdEvent(member));
        }
    }

    public void returnBook(int memberId, int bookId) {

        Borrowing borrowing = borrowings.stream()
                .filter(b -> b.getMember().getId() == memberId
                        && b.getBook().getId() == bookId)
                .findFirst()
                .orElseThrow(() -> new BorrowingException(
                        "This member has not borrowed this book."));

        borrowing.getBook().setAvailable(true);
        borrowing.getMember().returnBook();
        borrowings.remove(borrowing);

        System.out.println(borrowing.getMember().getName()
                + " returned: " + borrowing.getBook().getTitle());
    }
}
