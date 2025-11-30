package com.higuitar.projectm5.repository;

import com.higuitar.projectm5.model.Book;
import com.higuitar.projectm5.model.Status;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepo implements BookRepository{

    private final Map<Long, Book> books;
    private final AtomicLong newId;

    public InMemoryBookRepo() {this.books = new HashMap<>(); newId = new AtomicLong(1L);}

    @Override
    public Book createBook(Book newBook) {
        newBook.setId(idGenerator());
        newBook.setStatus(Status.AVAILABLE);
        return books.put(newBook.getId(), newBook);
    }

    @Override
    public Collection<Book> getBooks() {
        return books.values();
    }

    @Override
    public Book updateBook(Long id, Book newInfo) {
        if(newInfo == null){
            throw new IllegalArgumentException("New info cannot be null");
        }
        return Optional.ofNullable(books.get(id))
                .map(newbook -> {
                    newbook.setId(newbook.getId());
                    newbook.setTitle(newInfo.getTitle());
                    newbook.setAuthor(newInfo.getAuthor());
                    newbook.setIsbn(newInfo.getIsbn());
                    newbook.setGender(newInfo.getGender());
                    newbook.setYear(newInfo.getYear());
                    newbook.setStatus(newInfo.getStatus());
                    return newbook;
                })
                .orElseThrow(() -> new NullPointerException("Could not find book with id: " + id));
    }

    @Override
    public void deleteBook(Long id) {
        books.remove(id);
    }

    private Long idGenerator(){
        return newId.getAndIncrement();
    }
}
