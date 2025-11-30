package com.higuitar.projectm5.service;

import com.higuitar.projectm5.model.Book;
import com.higuitar.projectm5.model.Status;
import com.higuitar.projectm5.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class BookServiceImp implements BookService{

    private final BookRepository bookRepository;

    public BookServiceImp(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book create(Book book) {
        return bookRepository.createBook(book);
    }

    @Override
    public Collection<Book> getAll() {
        return bookRepository.getBooks();
    }

    @Override
    public Book getById(Long id) {
        var books = bookRepository.getBooks();
        if(books.isEmpty()){
            throw new NullPointerException("There aren't books to show!");
        }
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Could not found book with id: " + id));
    }

    @Override
    public Book updateBook(Long id, Book newInfo) {
        return bookRepository.updateBook(id, newInfo);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteBook(id);
    }

    @Override
    public Collection<Book> findByText(String text) {
        if(text.isBlank()){
            throw new IllegalArgumentException("Must be have a some text!");
        }
        var books = bookRepository.getBooks();
        return books.stream()
                .filter(book -> {
                    boolean matchesTitle = book.getTitle() != null && book.getTitle()
                            .toLowerCase().contains(text.toLowerCase());
                    boolean matchesAuthor = book.getAuthor() != null && book.getAuthor()
                            .toLowerCase().contains(text.toLowerCase());
                    return matchesTitle || matchesAuthor;
                })
                .toList();
    }

    @Override
    public void borrowed(Long id) {
        var newBook = getById(id);
        newBook.setStatus(Status.BORROWED);
    }

    @Override
    public void available(Long id) {
        var newBook = getById(id);
        newBook.setStatus(Status.AVAILABLE);
    }
}
