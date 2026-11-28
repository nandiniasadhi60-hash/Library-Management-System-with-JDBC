
package com.library;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MemberDAO {

    // Add a new library member
    public void addMember(Scanner scanner) {

        System.out.println("\n===== Add New Member =====");

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        System.out.print("Enter member email: ");
        String email = scanner.nextLine();

        System.out.print("Enter member phone: ");
        String phone = scanner.nextLine();

        String sql = "INSERT INTO members (name, email, phone) "
                   + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, phone);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Member added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding member: " + e.getMessage());
        }
    }

    // Display all library members
    public void viewMembers() {

        String sql = "SELECT * FROM members";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n===== Library Members =====");

            while (resultSet.next()) {

                int memberId = resultSet.getInt("member_id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                String phone = resultSet.getString("phone");

                System.out.println("-------------------------");
                System.out.println("Member ID: " + memberId);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Phone: " + phone);
            }

        } catch (SQLException e) {
            System.out.println("Error viewing members: " + e.getMessage());
        }
    }
}
