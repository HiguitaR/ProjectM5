package com.higuitar.projectm5.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a book entity with relevant attributes and methods
 * for handling book-related operations.
 *
 * The Book class encapsulates details such as the book's unique identifier,
 * title, author, ISBN, year of publication, gender category, and availability status.
 * It also overrides key methods for equality and hash code.
 *
 * Attributes:
 * - id: A unique identifier for the book.
 * - title: The title of the book.
 * - author: The name of the author.
 * - isbn: A globally unique identifier number for the book.
 * - year: The year of publication for the book, with a constraint
 *         that it must be a past or present date.
 * - gender: The gender (category/genre) assigned to the book.
 * - status: The availability status of the book, which can vary between
 *           borrowed or available.
 *
 * Annotations are used for validation and to provide additional metadata
 * for schema generation in API documentation purposes.
 *
 * The equality between book objects is determined by comparing their
 * IDs and ISBN values.
 */
@Schema(description = "Represent a Book")
public class Book {

    @Schema(description = "Automatically generated unique identifier", example = "1")
    private Long id;
    @Schema(description = "Book Title")
    @NotBlank
    private String title;
    @Schema(description = "Name a book author")
    @NotBlank
    private String author;
    @Schema(description = "Global unique identifier number")
    @NotNull
    private Integer isbn;
    @Schema(description = "Year of publication", example = "yyyy-mm-dd")
    @NotNull
    @PastOrPresent
    private LocalDate year;
    @Schema(description = "Book gender")
    @NotBlank
    private String gender;
    @Schema(description = "Book status", example = "AVAILABLE")
    private Status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {this.id = id;}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getIsbn() {
        return isbn;
    }

    public void setIsbn(Integer isbn) {
        this.isbn = isbn;
    }

    public LocalDate getYear() {
        return year;
    }

    public void setYear(LocalDate year) {
        this.year = year;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(getId(), book.getId()) && Objects.equals(getIsbn(), book.getIsbn());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getIsbn());
    }
}
