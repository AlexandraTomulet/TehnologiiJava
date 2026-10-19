
package lab3.homework.aspect;

import lab3.homework.model.Book;
import lab3.homework.model.Member;
import lab3.homework.repository.BookRepository;
import lab3.homework.repository.MemberRepository;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class BorrowingLoggingAspect {

    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;

    public BorrowingLoggingAspect(
            MemberRepository memberRepository,
            BookRepository bookRepository) {
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
    }

    @Around("execution(* lab3.homework.service.BorrowingService.borrowBook(..))"
            + " || execution(* lab3.homework.service.BorrowingService.returnBook(..))")
    public Object logOperation(ProceedingJoinPoint joinPoint) throws Throwable {

        int memberId = (int) joinPoint.getArgs()[0];
        int bookId = (int) joinPoint.getArgs()[1];

        Member member = memberRepository.findById(memberId).orElse(null);
        Book book = bookRepository.findById(bookId).orElse(null);

        String memberName = member != null ? member.getName() : "Unknown";
        String bookTitle = book != null ? book.getTitle() : "Unknown";

        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.nanoTime() - start;

            System.out.println("[LOG] Method: "
                    + joinPoint.getSignature().getName()
                    + ", Member: " + memberName
                    + ", Book: " + bookTitle
                    + ", Time: " + duration / 1_000_000.0 + " ms");
        }
    }
}
