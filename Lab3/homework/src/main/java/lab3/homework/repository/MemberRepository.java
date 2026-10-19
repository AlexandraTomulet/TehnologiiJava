
package lab3.homework.repository;

import lab3.homework.model.Member;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MemberRepository {

    private final List<Member> members = new ArrayList<>();

    public MemberRepository() {
        members.add(new Member(1, "Alex", "STUDENT"));
        members.add(new Member(2, "Maria", "REGULAR"));
        members.add(new Member(3, "Andrei", "PREMIUM"));
    }

    public Optional<Member> findById(int id) {
        return members.stream()
                .filter(member -> member.getId() == id)
                .findFirst();
    }

    public List<Member> findAll() {
        return members;
    }
}
