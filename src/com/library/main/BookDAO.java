package com.library.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

    // ADD BOOK
    public static void addBook(Book book) {

        String sql = "INSERT INTO books (title, author, is_issued) VALUES (?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthorName());
            ps.setBoolean(3, book.isIssued());

            ps.executeUpdate();

            System.out.println("Book saved into database successfully.");

            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while saving book into database.");
            e.printStackTrace();
        }
    }

    // VIEW ALL BOOKS
    public static void viewAllBooks() {

        String sql = "SELECT * FROM books";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- LIST OF BOOKS ---");

            boolean found = false;

            while (rs.next()) {
                found = true;

                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                boolean issued = rs.getBoolean("is_issued");

                String status = issued ? "Issued" : "Available";

                System.out.println(id + ". " + title + " - " + author + " [" + status + "]");
            }

            if (!found) {
                System.out.println("No books found in database.");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while fetching books from database.");
            e.printStackTrace();
        }
    }

    // ISSUE BOOK
    public static void issueBook(int bookId) {

        String sql = "UPDATE books SET is_issued = true WHERE book_id = ? AND is_issued = false";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully.");
            } else {
                System.out.println("Book not found or already issued.");
            }

            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while issuing book.");
            e.printStackTrace();
        }
    }

    // RETURN BOOK
    public static void returnBook(int bookId) {

        String sql = "UPDATE books SET is_issued = false WHERE book_id = ? AND is_issued = true";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully.");
            } else {
                System.out.println("Book not found or not issued.");
            }

            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while returning book.");
            e.printStackTrace();
        }
    }

    // SEARCH BY ID
    public static void searchBookById(int bookId) {

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                boolean issued = rs.getBoolean("is_issued");

                String status = issued ? "Issued" : "Available";

                System.out.println("\nBook Found");
                System.out.println("ID     : " + id);
                System.out.println("Title  : " + title);
                System.out.println("Author : " + author);
                System.out.println("Status : " + status);

            } else {
                System.out.println("Book not found with this ID.");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while searching book by ID.");
            e.printStackTrace();
        }
    }

    // SEARCH BY TITLE
    public static void searchBookByTitle(String titleInput) {

        String sql = "SELECT * FROM books WHERE title LIKE ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + titleInput + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                boolean issued = rs.getBoolean("is_issued");

                String status = issued ? "Issued" : "Available";

                System.out.println("\nID     : " + id);
                System.out.println("Title  : " + title);
                System.out.println("Author : " + author);
                System.out.println("Status : " + status);
                System.out.println("-----------------------");
            }

            if (!found) {
                System.out.println("No books found with this title.");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while searching book by title.");
            e.printStackTrace();
        }
    }

    // DELETE BOOK
    public static void deleteBook(int bookId) {

        String sql = "DELETE FROM books WHERE book_id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book deleted successfully.");
            } else {
                System.out.println("Book not found with this ID.");
            }

            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error while deleting book.");
            e.printStackTrace();
        }
    }
}
