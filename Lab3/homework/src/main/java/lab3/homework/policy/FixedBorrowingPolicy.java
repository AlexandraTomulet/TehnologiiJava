
package lab3.homework.policy;

import lab3.homework.model.Member;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
        name = "library.borrowing-policy",
        havingValue = "fixed",
        matchIfMissing = true
)
public class FixedBorrowingPolicy implements BorrowingPolicy {

    @Value("${library.fixed-limit:3}")
    private int limit;

    @Override
    public int getBorrowingLimit(Member member) {
        return limit;
    }
}
