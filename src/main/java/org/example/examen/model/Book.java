package org.example.examen.model;

public class Book {

    private int bookId;
    private String title;
    private String category;
    private int publishYear;
    private int authorId;
    private boolean isAvailable;

    // Constructor gol
    public Book() {
    }

    // Constructor complet
    public Book(int bookId, String title, String category, int publishYear,
                int authorId, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.category = category;
        this.publishYear = publishYear;
        this.authorId = authorId;
        this.isAvailable = isAvailable;
    }

    // Constructor fără ID (INSERT)
    public Book(String title, String category, int publishYear,
                int authorId, boolean isAvailable) {
        this.title = title;
        this.category = category;
        this.publishYear = publishYear;
        this.authorId = authorId;
        this.isAvailable = isAvailable;
    }

    // Getters & Setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
