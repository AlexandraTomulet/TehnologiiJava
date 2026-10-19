
package lab3.homework.event;

import lab3.homework.model.Member;

public class MemberBorrowingThresholdEvent {

    private final Member member;

    public MemberBorrowingThresholdEvent(Member member) {
        this.member = member;
    }

    public Member getMember() {
        return member;
    }
}
