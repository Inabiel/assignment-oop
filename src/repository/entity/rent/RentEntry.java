package repository.entity.rent;

import java.time.LocalDateTime;

import repository.entity.book.Book;
import repository.entity.user.Member;

public class RentEntry {
    private final int id;
    private final Member member;
    private final Book book;
    private final LocalDateTime rentedAt;
    private LocalDateTime returnedAt;

    public RentEntry(int id, Member member, Book book) {
        this.id = id;
        this.member = member;
        this.book = book;
        this.rentedAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDateTime getRentedAt() { return rentedAt; }
    public LocalDateTime getReturnedAt() { return returnedAt; }
    public boolean isReturned() { return returnedAt != null; }

    public void markReturned() {
        returnedAt = LocalDateTime.now();
    }
}
