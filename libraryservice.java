
package com.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LibraryService {

    // Borrow a book
    public void borrowBook(Scanner scanner) {

        System.out.println("\n===== Borrow Book =====");

        System.out.print("Enter Book ID: ");
        int bookId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Member ID: ");
        int memberId = Integer.parseInt(scanner.nextLine());

        String checkBook =
                "SELECT quantity FROM books WHERE book_id = ?";

        String checkMember =
                "SELECT member_id FROM members WHERE member_id = ?";

        String borrowBook =
                "INSERT INTO borrow_records "
                + "(book_id, member_id, borrow_date, return_date) "
                + "VALUES (?, ?, CURRENT_DATE, NULL)";

        String updateQuantity =
                "UPDATE books SET quantity = quantity - 1 "
                + "WHERE book_id = ? AND quantity > 0";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                // Check whether the book exists and is available
                try (PreparedStatement statement =
                             connection.prepareStatement(checkBook)) {

                    statement.setInt(1, bookId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        if (!resultSet.next()) {
                            System.out.println("Book not found.");
                            connection.rollback();
                            return;
                        }

                        if (resultSet.getInt("quantity") <= 0) {
                            System.out.println("Book is not available.");
                            connection.rollback();
                            return;
                        }
                    }
                }

                // Check whether the member exists
                try (PreparedStatement statement =
                             connection.prepareStatement(checkMember)) {

                    statement.setInt(1, memberId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        if (!resultSet.next()) {
                            System.out.println("Member not found.");
                            connection.rollback();
                            return;
                        }
                    }
                }

                // Insert borrowing record
                try (PreparedStatement statement =
                             connection.prepareStatement(borrowBook)) {

                    statement.setInt(1, bookId);
                    statement.setInt(2, memberId);
                    statement.executeUpdate();
                }

                // Reduce available quantity
                try (PreparedStatement statement =
                             connection.prepareStatement(updateQuantity)) {

                    statement.setInt(1, bookId);
                    statement.executeUpdate();
                }

                connection.commit();

                System.out.println("Book borrowed successfully!");

            } catch (SQLException e) {
                connection.rollback();
                System.out.println("Borrowing failed: " + e.getMessage());

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // Return a borrowed book
    public void returnBook(Scanner scanner) {

        System.out.println("\n===== Return Book =====");

        System.out.print("Enter Borrow Record ID: ");
        int recordId = Integer.parseInt(scanner.nextLine());

        String checkRecord =
                "SELECT book_id FROM borrow_records "
                + "WHERE record_id = ? AND return_date IS NULL";

        String updateRecord =
                "UPDATE borrow_records SET return_date = CURRENT_DATE "
                + "WHERE record_id = ? AND return_date IS NULL";

        String updateQuantity =
                "UPDATE books SET quantity = quantity + 1 "
                + "WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int bookId;

                // Find the active borrowing record
                try (PreparedStatement statement =
                             connection.prepareStatement(checkRecord)) {

                    statement.setInt(1, recordId);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        if (!resultSet.next()) {
                            System.out.println(
                                    "Borrow record not found "
                                    + "or book already returned."
                            );

                            connection.rollback();
                            return;
                        }

                        bookId = resultSet.getInt("book_id");
                    }
                }

                // Mark the book as returned
                try (PreparedStatement statement =
                             connection.prepareStatement(updateRecord)) {

                    statement.setInt(1, recordId);
                    statement.executeUpdate();
                }

                // Increase available book quantity
                try (PreparedStatement statement =
                             connection.prepareStatement(updateQuantity)) {

                    statement.setInt(1, bookId);
                    statement.executeUpdate();
                }

                connection.commit();

                System.out.println("Book returned successfully!");

            } catch (SQLException e) {
                connection.rollback();
                System.out.println("Returning failed: " + e.getMessage());

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
