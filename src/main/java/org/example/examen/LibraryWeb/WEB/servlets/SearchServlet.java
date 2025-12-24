package org.example.examen.LibraryWeb.WEB.servlets;

import org.example.examen.dao.BookDAO;
import org.example.examen.dao.BookDAOImpl;
import org.example.examen.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private BookDAO bookDAO = new BookDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<h1>Căutare după autor</h1>");
        out.println("<form method='post'>");
        out.println("Author Name: <input type='text' name='authorName' required>");
        out.println("<input type='submit' value='Caută'>");
        out.println("</form>");
        out.println("<a href='index.html'>Acasă</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String authorName = req.getParameter("authorName");
        List<Book> books = bookDAO.findByAuthorName(authorName);

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<h1>Rezultate pentru: " + authorName + "</h1>");
        out.println("<table border='1'>");
        out.println("<tr><th>ID</th><th>Title</th><th>Category</th><th>Year</th><th>Author ID</th><th>Available</th></tr>");

        for(Book b : books) {
            out.println("<tr>");
            out.println("<td>" + b.getBookId() + "</td>");
            out.println("<td>" + b.getTitle() + "</td>");
            out.println("<td>" + b.getCategory() + "</td>");
            out.println("<td>" + b.getPublishYear() + "</td>");
            out.println("<td>" + b.getAuthorId() + "</td>");
            out.println("<td>" + (b.isAvailable() ? "Yes" : "No") + "</td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("<a href='index.html'>Acasă</a>");
    }
}
