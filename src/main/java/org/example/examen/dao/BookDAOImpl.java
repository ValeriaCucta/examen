package org.example.examen.dao;

import org.example.examen.db.DBConnection;
import org.example.examen.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAO {

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()){
                Book b = new Book();
                b.setBookId(rs.getInt("book_id"));
                b.setTitle(rs.getString("title"));
                b.setCategory(rs.getString("category"));
                b.setPublishYear(rs.getInt("publish_year"));
                b.setAuthorId(rs.getInt("author_id"));
                b.setAvailable(rs.getInt("is_available") == 1);
                books.add(b);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }

    @Override
    public void insert(Book book) {
        String sql = "INSERT INTO books(title, category, publish_year, author_id, is_available) VALUES(?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getCategory());
            ps.setInt(3, book.getPublishYear());
            ps.setInt(4, book.getAuthorId());
            ps.setInt(5, book.isAvailable() ? 1 : 0);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Book book) {
        String sql = "UPDATE books SET title=?, category=?, publish_year=?, author_id=?, is_available=? WHERE book_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getCategory());
            ps.setInt(3, book.getPublishYear());
            ps.setInt(4, book.getAuthorId());
            ps.setInt(5, book.isAvailable() ? 1 : 0);
            ps.setInt(6, book.getBookId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(int bookId) {
        String sql = "DELETE FROM books WHERE book_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Book> findByAuthorName(String authorName) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.* FROM books b JOIN authors a ON b.author_id = a.author_id WHERE a.full_name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + authorName + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Book b = new Book();
                b.setBookId(rs.getInt("book_id"));
                b.setTitle(rs.getString("title"));
                b.setCategory(rs.getString("category"));
                b.setPublishYear(rs.getInt("publish_year"));
                b.setAuthorId(rs.getInt("author_id"));
                b.setAvailable(rs.getInt("is_available") == 1);
                books.add(b);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }
}