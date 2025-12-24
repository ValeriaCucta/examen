package org.example.examen.dao;

import org.example.examen.db.DBConnection;
import org.example.examen.model.Loan;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LoanDAOImpl implements LoanDAO {

    @Override
    public void insertLoan(Loan loan) {
        String sql = "INSERT INTO loans(book_id, borrower_name, loan_date, due_date, return_date) VALUES (?, ?, ?, ?, NULL)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, loan.getBookId());
            ps.setString(2, loan.getBorrowerName());
            ps.setString(3, loan.getLoanDate().toString());
            ps.setString(4, loan.getDueDate().toString());
            ps.executeUpdate();

            // actualizare disponibilitate carte
            String updateBook = "UPDATE books SET is_available = 0 WHERE book_id = ?";
            PreparedStatement ps2 = conn.prepareStatement(updateBook);
            ps2.setInt(1, loan.getBookId());
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void returnLoan(int loanId) {
        String sql = "UPDATE loans SET return_date=? WHERE loan_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, LocalDate.now().toString());
            ps.setInt(2, loanId);
            ps.executeUpdate();

            // facem cartea disponibilă
            String bookSql =
                    "UPDATE books SET is_available=1 WHERE book_id = " +
                            "(SELECT book_id FROM loans WHERE loan_id=?)";

            PreparedStatement ps2 = conn.prepareStatement(bookSql);
            ps2.setInt(1, loanId);
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Loan l = new Loan();
                l.setLoanId(rs.getInt("loan_id"));
                l.setBookId(rs.getInt("book_id"));
                l.setBorrowerName(rs.getString("borrower_name"));
                l.setLoanDate(LocalDate.parse(rs.getString("loan_date")));
                l.setDueDate(LocalDate.parse(rs.getString("due_date")));

                if (rs.getString("return_date") != null) {
                    l.setReturnDate(LocalDate.parse(rs.getString("return_date")));
                }

                loans.add(l);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loans;
    }
}
