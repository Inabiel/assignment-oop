package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import repository.entity.book.Book;
import repository.entity.rent.RentEntry;
import repository.entity.user.Member;

public class RentRepository {
    private final List<RentEntry> entries = new ArrayList<>();
    private int nextId = 1;

    public RentEntry[] findAll() {
        return entries.toArray(new RentEntry[0]);
    }

    public RentEntry find(int id) {
        return entries.stream()
                .filter(entry -> entry.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Catatan peminjaman tidak ditemukan: " + id));
    }

    public RentEntry insert(Member member, Book book) {
        RentEntry entry = new RentEntry(nextId++, member, book);
        entries.add(entry);
        return entry;
    }

    public boolean hasActiveEntryFor(Member member) {
        return entries.stream().anyMatch(entry -> !entry.isReturned() && entry.getMember() == member);
    }

    public boolean hasActiveEntryFor(Book book) {
        return entries.stream().anyMatch(entry -> !entry.isReturned() && entry.getBook() == book);
    }
}
