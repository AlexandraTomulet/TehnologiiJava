
package lab3.homework.policy;

import lab3.homework.model.Member;

public interface BorrowingPolicy {

    int getBorrowingLimit(Member member);
}
