
package lab3.homework.policy;

import lab3.homework.model.Member;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(
        name = "library.borrowing-policy",
        havingValue = "role-based"
)
public class RoleBasedBorrowingPolicy implements BorrowingPolicy {

    @Override
    public int getBorrowingLimit(Member member) {
        return switch (member.getRole().toUpperCase()) {
            case "STUDENT" -> 2;
            case "REGULAR" -> 3;
            case "PREMIUM" -> 5;
            default -> 1;
        };
    }
}
