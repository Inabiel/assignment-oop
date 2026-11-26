package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

import repository.entity.user.Member;

public class MemberRepository {
    private final List<Member> members = new ArrayList<>();

    public Member[] findAll() {
        return members.toArray(new Member[0]);
    }

    public boolean insert(Member member) {
        if (member == null) {
            return false;
        }

        members.add(member);
        return true;
    }

    public Member find(String name){
        return members.stream()
                .filter(member -> member.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Anggota tidak ditemukan: " + name));
    }

    public boolean update(String name, Member memberData) {
        if (memberData == null) {
            return false;
        }

        ListIterator<Member> iterator = members.listIterator();
        while (iterator.hasNext()) {
            if (iterator.next().getName().equals(name)) {
                iterator.set(memberData);
                return true;
            }
        }

        throw new NoSuchElementException("Anggota tidak ditemukan: " + name);
    }
}
