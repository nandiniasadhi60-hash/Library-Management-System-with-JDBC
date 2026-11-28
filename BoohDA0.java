
package com.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BookDAO {

    // Add a new book
    public void addBook(Scanner scanner) {

        System.out.println("\n===== ADD BOOK =====");

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author name: ");
        String author = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter quantity: ");

        int quantity;

        try {
            quantity = Integer.parseInt(scanner.nextLine());

            if (quantity < 0) {
                System.out.println("Quantity cannot be negative!");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid quantity!");
            return;
        }

        String sql = "INSERT INTO books "
                + "(title, author, category, quantity) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }


    // View all books
    public void viewBooks() {

        System.out.println("\n===== ALL BOOKS =====");

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("------------------------");
                System.out.println("Book ID: " + rs.getInt("book_id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No books found!");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing books: " + e.getMessage());
        }
    }


    // Search book by ID
    public void searchBook(Scanner scanner) {

        System.out.println("\n===== SEARCH BOOK =====");

        System.out.print("Enter book ID: ");

        int bookId;

        try {
            bookId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid book ID!");
            return;
        }

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Book ID: " + rs.getInt("book_id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));

                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching book: " + e.getMessage());
        }
    }


    // Update book details
    public void updateBook(Scanner scanner) {

        System.out.println("\n===== UPDATE BOOK =====");

        System.out.print("Enter book ID to update: ");

        int bookId;

        try {
            bookId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid book ID!");
            return;
        }

        System.out.print("Enter new title: ");
        String title = scanner.nextLine();

        System.out.print("Enter new author: ");
        String author = scanner.nextLine();

        System.out.print("Enter new category: ");
        String category = scanner.nextLine();

        System.out.print("Enter new quantity: ");

        int quantity;

        try {
            quantity = Integer.parseInt(scanner.nextLine());

            if (quantity < 0) {
                System.out.println("Quantity cannot be negative!");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity!");
            return;
        }

        String sql = "UPDATE books SET title = ?, author = ?, "
                + "category = ?, quantity = ? WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);
            ps.setInt(5, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book updated successfully!");
            } else {
                System.out.println("Book ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating book: " + e.getMessage());
        }
    }


    // Delete a book
    public void deleteBook(Scanner scanner) {

        System.out.println("\n===== DELETE BOOK =====");

        System.out.print("Enter book ID to delete: ");

        int bookId;

        try {
            bookId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid book ID!");
            return;
        }

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Book ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
        }
    }
}
