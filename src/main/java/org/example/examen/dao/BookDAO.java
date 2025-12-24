package org.example.examen.dao;

import org.example.examen.model.Book;
import java.util.List;

public interface BookDAO {
    List<Book> findAll();
    void insert(Book book);
    void update(Book book);
    void delete(int bookId);
    List<Book> findByAuthorName(String authorName);
}