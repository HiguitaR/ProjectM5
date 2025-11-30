package com.higuitar.projectm5.controller;

import com.higuitar.projectm5.model.Book;
import com.higuitar.projectm5.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

/**
 * REST controller for managing book-related operations in the library system.
 * Provides endpoints for creating, retrieving, updating, deleting, and searching for books,
 * as well as managing their availability status.
 */
@Tag(name = "Books", description = "Books management API")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    /**
     * Constructs a new BookController instance for managing book-related operations.
     *
     * @param bookService the service layer component responsible for handling business logic
     *                    related to books, which is injected as a dependency.
     */
    public BookController(BookService bookService) {this.bookService = bookService;}

    /**
     * Retrieves a collection of all books available in the system.
     *
     * @return a collection of {@link Book} objects representing all books stored in the system.
     */
    @Operation(summary = "List all the books",
            description = "Returns information about the books stored in the system")
    @ApiResponse(responseCode = "200", description = "Connection with server successful!")
    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public Collection<Book> getBooks(){return bookService.getAll();}

    /**
     * Retrieves information about a specific book from the system based on its unique identifier.
     *
     * @param id the unique identifier of the book to be retrieved
     * @return the {@link Book} object containing information about the requested book
     */
    @Operation(summary = "List book by id",
            description = "Returns information about the book stored in the system")
    @ApiResponse(responseCode = "200", description = "Could find the book successful!")
    @GetMapping(value = "{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Book getById(@PathVariable Long id){
        return bookService.getById(id);
    }

    /**
     * Searches for books that contain the specified text in their title, author, or description.
     *
     * @param text the text to search for in the books' details
     * @return a collection of {@link Book} objects that match the search criteria
     */
    @Operation(summary = "List book by text",
            description = "Returns information about the book stored in the system")
    @ApiResponse(responseCode = "200", description = "Could find the book successful!")
    @GetMapping(value = "/search", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Collection<Book> findByText(@RequestParam String text){
        return bookService.findByText(text);
    }

    /**
     * Creates a new book in the library system.
     *
     * @param book the {@link Book} object containing the information about the book to be created
     * @return the newly created {@link Book} object
     */
    @Operation(summary = "Create a new book info!",
            description = "Create a new book on the library system")
    @ApiResponse(responseCode = "200", description = "Created book successful!")
    @PostMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public Book create(@io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "New book info", required = true, content = @Content(
                    schema = @Schema(implementation = Book.class)))
                           @RequestBody @Valid Book book){
        return bookService.create(book);
    }

    /**
     * Updates an existing book in the library system.
     *
     * @param id the unique identifier of the book to be updated
     * @param book the {@link Book} object containing the updated information for the book
     * @return the updated {@link Book} object after the changes have been applied
     */
    @Operation(summary = "Update a book info!",
            description = "Update a book on the library system")
    @ApiResponse(responseCode = "200", description = "Updated book successful!")
    @PutMapping(value = "{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Book updateBook(@PathVariable Long id,
                           @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Update book info", required = true, content = @Content(
            schema = @Schema(implementation = Book.class)))@RequestBody @Valid Book book){
        return bookService.updateBook(id, book);
    }

    /**
     * Updates the status of a book to indicate it has been borrowed.
     *
     * @param id the unique identifier of the book to be marked as borrowed
     */
    @Operation(summary = "Status change",
            description = "Update a book with borrowed status")
    @ApiResponse(responseCode = "200", description = "Updated book successful!")
    @PutMapping(value = "{id}/borrow",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public void borrowedBook(@PathVariable Long id){
        bookService.borrowed(id);
    }

    /**
     * Updates the status of a book to indicate it is available.
     *
     * @param id the unique identifier of the book to be marked as available
     */
    @Operation(summary = "Status change",
            description = "Update a book with available status")
    @ApiResponse(responseCode = "200", description = "Updated book successful!")
    @PutMapping(value = "{id}/available",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public void availableBook(@PathVariable Long id){
        bookService.available(id);
    }

    /**
     * Deletes a book from the library system using its unique identifier.
     *
     * @param id the unique identifier of the book to be deleted
     */
    @Operation(summary = "Book delete",
            description = "Delete a book by id")
    @ApiResponse(responseCode = "200", description = "Deleted book successful!")
    @DeleteMapping(value = "{id}/delete",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }
}
