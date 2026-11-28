
package com.library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        LibraryService libraryService = new LibraryService();

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Add Member");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");
            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        bookDAO.addBook(scanner);
                        break;

                    case 2:
                        bookDAO.viewBooks();
                        break;

                    case 3:
                        bookDAO.searchBook(scanner);
                        break;

                    case 4:
                        bookDAO.updateBook(scanner);
                        break;

                    case 5:
                        bookDAO.deleteBook(scanner);
                        break;

                    case 6:
                        memberDAO.addMember(scanner);
                        break;

                    case 7:
                        libraryService.borrowBook(scanner);
                        break;

                    case 8:
                        libraryService.returnBook(scanner);
                        break;

                    case 9:
                        System.out.println(
                            "Thank you for using Library Management System!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice! Please select 1 to 9."
                        );
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 9);

        scanner.close();
    }
}
