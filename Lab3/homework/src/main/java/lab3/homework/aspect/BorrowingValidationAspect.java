
package lab3.homework.aspect;

import lab3.homework.model.Book;
import lab3.homework.model.Member;
import lab3.homework.policy.BorrowingPolicy;
import lab3.homework.repository.BookRepository;
import lab3.homework.repository.MemberRepository;
import lab3.homework.service.BorrowingException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class BorrowingValidationAspect {

    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;
    private final BorrowingPolicy borrowingPolicy;

    public BorrowingValidationAspect(
            MemberRepository memberRepository,
            BookRepository bookRepository,
            BorrowingPolicy borrowingPolicy) {
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
        this.borrowingPolicy = borrowingPolicy;
    }

    @Before("execution(* lab3.homework.service.BorrowingService.borrowBook(..))"
            + " && args(memberId, bookId)")
    public void validateBorrowing(int memberId, int bookId) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BorrowingException(
                        "Member not found: " + memberId));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BorrowingException(
                        "Book not found: " + bookId));

        if (!book.isAvailable()) {
            throw new BorrowingException(
                    "Book is not available: " + book.getTitle());
        }

        int limit = borrowingPolicy.getBorrowingLimit(member);

        if (member.getBorrowedBooks() >= limit) {
            throw new BorrowingException(
                    member.getName() + " reached the borrowing limit of " + limit);
        }

        System.out.println("[VALIDATION] Borrowing allowed for "
                + member.getName());
    }
}
