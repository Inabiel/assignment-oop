package service;

import java.util.NoSuchElementException;

import repository.BookRepository;
import repository.MemberRepository;
import repository.RentRepository;
import repository.entity.book.Book;
import repository.entity.rent.RentEntry;
import repository.entity.user.Member;
import repository.entity.user.RegularMember;
import repository.entity.user.StudentMember;

public class LibraryService {
    private final MemberRepository members = new MemberRepository();
    private final BookRepository books = new BookRepository();
    private final RentRepository rents = new RentRepository();

    public void seedDefaults() {
        members.insert(new RegularMember("Alex"));
        members.insert(new StudentMember("Sam"));
        books.insert(new Book("Dune", 3));
        books.insert(new Book("The Hobbit", 2));
    }

    public Member[] findAllMembers() { return members.findAll(); }
    public Book[] findAllBooks() { return books.findAll(); }
    public RentEntry[] findAllRentEntries() { return rents.findAll(); }
    public RentEntry findRentEntry(int id) { return rents.find(id); }

    public void createMember(String name, boolean student) {
        ensureMemberNameAvailable(name, null);
        members.insert(student ? new StudentMember(name) : new RegularMember(name));
    }

    public void updateMember(String oldName, String newName, boolean student) {
        Member current = members.find(oldName);
        if (rents.hasActiveEntryFor(current)) {
            throw new IllegalStateException("Anggota masih memiliki peminjaman aktif dan tidak dapat diperbarui.");
        }

        ensureMemberNameAvailable(newName, current);
        Member updated = student ? new StudentMember(newName) : new RegularMember(newName);
        members.update(oldName, updated);
    }

    public void createBook(String title, int stock) {
        ensureBookTitleAvailable(title, null);
        books.insert(new Book(title, stock));
    }

    public void updateBook(String oldTitle, String newTitle, int stock) {
        Book current = books.find(oldTitle);
        if (rents.hasActiveEntryFor(current)) {
            throw new IllegalStateException("Buku masih memiliki peminjaman aktif dan tidak dapat diperbarui.");
        }

        ensureBookTitleAvailable(newTitle, current);
        books.update(oldTitle, new Book(newTitle, stock));
    }

    public RentEntry rentBook(String memberName, String title) {
        Member member = members.find(memberName);
        Book book = books.find(title);
        if (member.getBorrowLimit() == 0) {
            throw new IllegalStateException("Anggota telah mencapai batas peminjaman.");
        }
        if (book.getStockLeft() == 0) {
            throw new IllegalStateException("Stok buku habis.");
        }

        member.setBorrowLimit(member.getBorrowLimit() - 1);
        book.setStockLeft(book.getStockLeft() - 1);
        return rents.insert(member, book);
    }

    public void returnRent(int id) {
        RentEntry entry = rents.find(id);
        if (entry.isReturned()) {
            throw new IllegalStateException("Buku pada catatan ini sudah dikembalikan.");
        }

        Book book = entry.getBook();
        Member member = entry.getMember();
        book.setStockLeft(book.getStockLeft() + 1);
        member.setBorrowLimit(member.getBorrowLimit() + 1);
        entry.markReturned();
    }

    private void ensureMemberNameAvailable(String name, Member current) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama anggota tidak boleh kosong.");
        }

        try {
            Member existing = members.find(name);
            if (existing != current) {
                throw new IllegalArgumentException("Anggota sudah terdaftar: " + name);
            }
        } catch (NoSuchElementException ignored) {
            // No existing member uses this name.
        }
    }

    private void ensureBookTitleAvailable(String title, Book current) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Judul buku tidak boleh kosong.");
        }

        try {
            Book existing = books.find(title);
            if (existing != current) {
                throw new IllegalArgumentException("Buku sudah terdaftar: " + title);
            }
        } catch (NoSuchElementException ignored) {
            // No existing book uses this title.
        }
    }
}
