package org.example.examen.fx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen.dao.AuthorDAO;
import org.example.examen.dao.AuthorDAOImpl;
import org.example.examen.dao.BookDAO;
import org.example.examen.dao.BookDAOImpl;
import org.example.examen.model.Author;
import org.example.examen.model.Book;

import java.util.List;

public class BooksController {

    @FXML
    private TableView<Book> tableBooks;

    @FXML
    private TableColumn<Book, Integer> colId;
    @FXML
    private TableColumn<Book, String> colTitle;
    @FXML
    private TableColumn<Book, String> colCategory;
    @FXML
    private TableColumn<Book, Integer> colYear;
    @FXML
    private TableColumn<Book, Boolean> colAvailable;

    @FXML
    private TextField txtTitle, txtCategory, txtYear;

    @FXML
    private ComboBox<Author> comboAuthor;

    private BookDAO bookDAO = new BookDAOImpl();
    private AuthorDAO authorDAO = new AuthorDAOImpl();
    private ObservableList<Book> bookList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getBookId()).asObject());
        colYear.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getPublishYear()).asObject());
        colAvailable.setCellValueFactory(cell -> new javafx.beans.property.SimpleBooleanProperty(cell.getValue().isAvailable()));

        loadAuthors();
        loadBooks();

        tableBooks.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) showBookDetails(newSelection);
                });
    }

    private void loadAuthors() {
        List<Author> authors = authorDAO.findAll();
        comboAuthor.setItems(FXCollections.observableArrayList(authors));
    }

    private void loadBooks() {
        bookList.setAll(bookDAO.findAll());
        tableBooks.setItems(bookList);
    }

    private void showBookDetails(Book book) {
        txtTitle.setText(book.getTitle());
        txtCategory.setText(book.getCategory());
        txtYear.setText(String.valueOf(book.getPublishYear()));

        // select author in combo
        for (Author a : comboAuthor.getItems()) {
            if (a.getAuthorId() == book.getAuthorId()) {
                comboAuthor.getSelectionModel().select(a);
                break;
            }
        }
    }

    @FXML
    void handleAdd() {
        if(txtTitle.getText().isEmpty() || txtCategory.getText().isEmpty() || txtYear.getText().isEmpty()
                || comboAuthor.getSelectionModel().isEmpty()) {
            showAlert("Complete all fields");
            return;
        }

        try {
            int year = Integer.parseInt(txtYear.getText());
            Author author = comboAuthor.getSelectionModel().getSelectedItem();
            Book book = new Book(txtTitle.getText(), txtCategory.getText(), year, author.getAuthorId(), true);
            bookDAO.insert(book);
            loadBooks();
            clearForm();
        } catch (NumberFormatException e) {
            showAlert("Year must be numeric");
        }
    }

    @FXML
    void handleUpdate() {
        Book selected = tableBooks.getSelectionModel().getSelectedItem();
        if(selected == null) { showAlert("Select a book"); return; }

        try {
            int year = Integer.parseInt(txtYear.getText());
            Author author = comboAuthor.getSelectionModel().getSelectedItem();
            selected.setTitle(txtTitle.getText());
            selected.setCategory(txtCategory.getText());
            selected.setPublishYear(year);
            selected.setAuthorId(author.getAuthorId());
            bookDAO.update(selected);
            loadBooks();
            clearForm();
        } catch (NumberFormatException e) {
            showAlert("Year must be numeric");
        }
    }

    @FXML
    void handleDelete() {
        Book selected = tableBooks.getSelectionModel().getSelectedItem();
        if(selected == null) { showAlert("Select a book"); return; }
        bookDAO.delete(selected.getBookId());
        loadBooks();
        clearForm();
    }

    @FXML
    void handleClear() {
        clearForm();
    }

    private void clearForm() {
        txtTitle.clear();
        txtCategory.clear();
        txtYear.clear();
        comboAuthor.getSelectionModel().clearSelection();
        tableBooks.getSelectionModel().clearSelection();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
