package org.example.examen.dao;

import org.example.examen.db.DBConnection;
import org.example.examen.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAOImpl implements AuthorDAO {

    @Override
    public List<Author> findAll() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT * FROM authors";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Author a = new Author();
                a.setAuthorId(rs.getInt("author_id"));
                a.setFullName(rs.getString("full_name"));
                a.setCountry(rs.getString("country"));
                authors.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return authors;
    }

    @Override
    public void insert(Author author) {
        String sql = "INSERT INTO authors(full_name, country) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, author.getFullName());
            ps.setString(2, author.getCountry());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
