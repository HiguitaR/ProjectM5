package com.higuitar.projectm5.service;

import com.higuitar.projectm5.model.Book;

import java.util.Collection;


/**
 * Service interface for managing book-related operations.
 * Provides methods to create, retrieve, update, delete, and search for books,
 * as well as manage their availability status.
 */
public interface BookService {
    /**
     * Creates and persists a new book.
     *
     * @param book the book to be created, containing all relevant details such as title, author, ISBN, year, genre, and status
     * @return the created book with its assigned unique identifier
     */
    Book create(Book book);

    /**
     * Retrieves a collection of all books available in the system.
     *
     * @return a collection of {@code Book} objects representing all books managed by the service
     */
    Collection<Book> getAll();

    /**
     * Retrieves a book by its unique identifier.
     *
     * @param id the unique identifier of the book to be retrieved
     * @return the {@code Book} object corresponding to the specified identifier
     * @throws NullPointerException if no book is found with the given identifier or if no books are available
     */
    Book getById(Long id);

    /**
     * Updates the information of an existing book identified by its unique identifier.
     *
     * @param id the unique identifier of the book to be updated
     * @param newInfo the new information for the book, such as title, author, ISBN, year, genre, or status
     * @return the updated {@code Book} object containing the modified information
     */
    Book updateBook(Long id, Book newInfo);

    /**
     * Deletes a book identified by its unique identifier.
     *
     * @param id the unique identifier of the book to be deleted
     */
    void deleteBook(Long id);

    /**
     * Searches for books whose title or author contains the specified textual fragment, regardless of case.
     *
     * @param text the text to be searched for within the titles and authors of the books
     * @return a collection of {@code Book} objects that match the specified text in their title or author
     * @throws IllegalArgumentException if the provided text is blank
     */
    Collection<Book> findByText(String text);

    /**
     * Updates the status of a book to indicate it has been borrowed.
     *
     * @param id the unique identifier of the book to be marked as borrowed
     * @throws NullPointerException if no book is found with the given identifier
     */
    void borrowed(Long id);

    /**
     * Updates the status of a book to indicate it is available.
     *
     * @param id the unique identifier of the book to be marked as available
     * @throws NullPointerException if no book is found with the given identifier
     */
    void available(Long id);
}
