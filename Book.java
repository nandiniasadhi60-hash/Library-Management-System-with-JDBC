
package com.library;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private int quantity;

    // Default constructor
    public Book() {
    }

    // Parameterized constructor
    public Book(int bookId, String title, String author,
                String category, int quantity) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
    }

    // Getters and setters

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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Display book details
    @Override
    public String toString() {

        return "Book ID: " + bookId
                + "\nTitle: " + title
                + "\nAuthor: " + author
                + "\nCategory: " + category
                + "\nAvailable Quantity: " + quantity;
    }
}
