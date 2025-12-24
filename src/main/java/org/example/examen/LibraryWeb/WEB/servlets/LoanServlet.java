package org.example.examen.LibraryWeb.WEB.servlets;

import org.example.examen.dao.BookDAO;
import org.example.examen.dao.BookDAOImpl;
import org.example.examen.dao.LoanDAO;
import org.example.examen.dao.LoanDAOImpl;
import org.example.examen.model.Book;
import org.example.examen.model.Loan;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/loan")
public class LoanServlet extends HttpServlet {

    private LoanDAO loanDAO = new LoanDAOImpl();
    private BookDAO bookDAO = new BookDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Book> books = bookDAO.findAll();
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<h1>Împrumut Carte</h1>");
        out.println("<form method='post'>");
        out.println("Borrower: <input type='text' name='borrower' required><br>");
        out.println("Book: <select name='bookId'>");

        for(Book b : books) {
            if(b.isAvailable()) {
                out.println("<option value='" + b.getBookId() + "'>" + b.getTitle() + "</option>");
            }
        }

        out.println("</select><br>");
        out.println("<input type='submit' value='Împrumută'>");
        out.println("</form>");
        out.println("<a href='index.html'>Acasă</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String borrower = req.getParameter("borrower");
        int bookId = Integer.parseInt(req.getParameter("bookId"));

        Loan loan = new Loan(bookId, borrower, LocalDate.now(), LocalDate.now().plusDays(14));
        loanDAO.insertLoan(loan);

        resp.sendRedirect("books");
    }
}
