package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

import repository.entity.book.Book;

public class BookRepository {
    private final List<Book> books = new ArrayList<>();

    public Book[] findAll() {
        return books.toArray(new Book[0]);
    }

    public boolean insert(Book book) {
        if (book == null) {
            return false;
        }

        books.add(book);
        return true;
    }

    public Book find(String title) {
        return books.stream()
                .filter(book -> book.getTitle().equals(title))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Buku tidak ditemukan: " + title));
    }

    public boolean update(String title, Book bookData) {
        if (bookData == null) {
            return false;
        }

        ListIterator<Book> iterator = books.listIterator();
        while (iterator.hasNext()) {
            if (iterator.next().getTitle().equals(title)) {
                iterator.set(bookData);
                return true;
            }
        }

        throw new NoSuchElementException("Buku tidak ditemukan: " + title);
    }
}
