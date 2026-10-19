
package lab3.homework.event;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class MemberBorrowingThresholdListener {

    @Value("${library.borrowing-alert-threshold:2}")
    private int threshold;

    @EventListener
    public void handleThresholdEvent(MemberBorrowingThresholdEvent event) {
        System.out.println("[EVENT] Alert! "
                + event.getMember().getName()
                + " has borrowed "
                + event.getMember().getBorrowedBooks()
                + " books (threshold: " + threshold + ")");
    }
}
