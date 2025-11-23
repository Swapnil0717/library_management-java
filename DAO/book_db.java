package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Models.Books;

public class book_db {

    private final String URL = "jdbc:mysql://localhost:3306/library";
    private final String USER = "root";
    private final String PASSWORD = "Pratiksha";

    public book_db() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found");
            e.printStackTrace();
        }
    }

    private Connection getconnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public boolean add_book(Books book) {
        // column names must match table
        String sql = "INSERT INTO Book (book_name, author_name, publisher_comp, price) VALUES (?, ?, ?, ?)";

        try (Connection con = getconnection();
             PreparedStatement pmt = con.prepareStatement(sql)) {

            // set parameters
            pmt.setString(1, book.getName());
            pmt.setString(2, book.getAuthor());
            pmt.setString(3, book.getPub_co());
            pmt.setInt(4, book.getPrice());

            int rows = pmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting book");
            e.printStackTrace();
            return false;
        }
    }

    public Books findBookById(int id) {
        String sql = "SELECT book_id, book_name, author_name, publisher_comp, price " +
                     "FROM Book WHERE book_id = ?";
    
        try (Connection con = getconnection();
             PreparedStatement pmt = con.prepareStatement(sql)) {
    
            pmt.setInt(1, id);
    
            try (ResultSet rs = pmt.executeQuery()) {
                if (rs.next()) {
                    int bookId = rs.getInt("book_id");
                    String name = rs.getString("book_name");
                    String author = rs.getString("author_name");
                    String pubCo = rs.getString("publisher_comp");
                    int price = rs.getInt("price");
    
                    // We ignore DB id in constructor or pass it
                    return new Books(bookId, name, author, pubCo, price);
                } else {
                    return null; // no record
                }
            }
    
        } catch (SQLException e) {
            System.out.println("Error finding book by id");
            e.printStackTrace();
            return null;
        }
    }
    

    public Books findBookByName(String book_name) {
        String sql = "SELECT book_id, book_name, author_name, publisher_comp, price " +
                     "FROM Book WHERE book_name LIKE ?";
    
        try (Connection con = getconnection();
             PreparedStatement pmt = con.prepareStatement(sql)) {
    
                pmt.setString(1, "%" + book_name + "%");

    
            try (ResultSet rs = pmt.executeQuery()) {
                if (rs.next()) {
                    int bookId = rs.getInt("book_id");
                    String name = rs.getString("book_name");
                    String author = rs.getString("author_name");
                    String pubCo = rs.getString("publisher_comp");
                    int price = rs.getInt("price");
    
                    // We ignore DB id in constructor or pass it
                    return new Books(bookId, name, author, pubCo, price);
                } else {
                    return null; // no record
                }
            }
    
        } catch (SQLException e) {
            System.out.println("Error finding book by name");
            e.printStackTrace();
            return null;
        }
    }
    
}
