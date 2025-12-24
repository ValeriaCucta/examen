package org.example.examen.dao;

import org.example.examen.model.Author;
import java.util.List;

public interface AuthorDAO {
    List<Author> findAll();
    void insert(Author author);
}