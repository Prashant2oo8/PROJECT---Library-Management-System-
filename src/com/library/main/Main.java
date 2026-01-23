package com.library.main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            // ADD BOOK
            if (choice == 1) {

                System.out.print("Enter Book Title: ");
                String title = scanner.nextLine();

                System.out.print("Enter Author Name: ");
                String authorName = scanner.nextLine();

                Book book = new Book(0, title, authorName);

                BookDAO.addBook(book);
            }

            // VIEW BOOKS
            else if (choice == 2) {
                BookDAO.viewAllBooks();
            }

            // ISSUE BOOK
            else if (choice == 3) {

                System.out.print("Enter Book ID to issue: ");
                int id = scanner.nextInt();

                BookDAO.issueBook(id);
            }

            // RETURN BOOK
            else if (choice == 4) {

                System.out.print("Enter Book ID to return: ");
                int id = scanner.nextInt();

                BookDAO.returnBook(id);
            }

            // SEARCH BOOK
            else if (choice == 5) {

                System.out.println("\nSearch by:");
                System.out.println("1. Book ID");
                System.out.println("2. Book Title");
                System.out.print("Enter your choice: ");

                int searchChoice = scanner.nextInt();
                scanner.nextLine();

                if (searchChoice == 1) {

                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();

                    BookDAO.searchBookById(id);
                }

                else if (searchChoice == 2) {

                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();

                    BookDAO.searchBookByTitle(title);
                }

                else {
                    System.out.println("Invalid search option.");
                }
            }

            // DELETE BOOK
            else if (choice == 6) {

                System.out.print("Enter Book ID to delete: ");
                int id = scanner.nextInt();

                BookDAO.deleteBook(id);
            }

            // EXIT
            else if (choice == 7) {
                System.out.println("Thank you for using Library Management System.");
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
