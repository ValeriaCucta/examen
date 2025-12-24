package org.example.examen.fx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen.dao.BookDAO;
import org.example.examen.dao.BookDAOImpl;
import org.example.examen.dao.LoanDAO;
import org.example.examen.dao.LoanDAOImpl;
import org.example.examen.model.Book;
import org.example.examen.model.Loan;

import java.time.LocalDate;
import java.util.List;

public class LoansController {

    @FXML
    private TableView<Loan> tableLoans;

    @FXML
    private TableColumn<Loan, Integer> colLoanId, colBookId;
    @FXML
    private TableColumn<Loan, String> colBorrower;
    @FXML
    private TableColumn<Loan, LocalDate> colLoanDate, colDueDate, colReturnDate;

    @FXML
    private ComboBox<Book> comboBooks;

    @FXML
    private TextField txtBorrower;

    private LoanDAO loanDAO = new LoanDAOImpl();
    private BookDAO bookDAO = new BookDAOImpl();
    private ObservableList<Loan> loanList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colLoanId.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getLoanId()).asObject());
        colBookId.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getBookId()).asObject());
        colLoanDate.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getLoanDate()));
        colDueDate.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getDueDate()));
        colReturnDate.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getReturnDate()));

        loadBooks();
        loadLoans();
    }

    private void loadBooks() {
        List<Book> books = bookDAO.findAll();
        ObservableList<Book> available = FXCollections.observableArrayList();
        for(Book b : books) {
            if(b.isAvailable()) available.add(b);
        }
        comboBooks.setItems(available);
    }

    private void loadLoans() {
        loanList.setAll(loanDAO.findAll());
        tableLoans.setItems(loanList);
    }

    @FXML
    void handleLoan() {
        Book selectedBook = comboBooks.getSelectionModel().getSelectedItem();
        String borrower = txtBorrower.getText();
        if(selectedBook == null || borrower.isEmpty()) {
            showAlert("Select a book and enter borrower name");
            return;
        }

        Loan loan = new Loan(selectedBook.getBookId(), borrower, LocalDate.now(), LocalDate.now().plusDays(14));
        loanDAO.insertLoan(loan);
        loadBooks();
        loadLoans();
        txtBorrower.clear();
    }

    @FXML
    void handleReturn() {
        Loan selectedLoan = tableLoans.getSelectionModel().getSelectedItem();
        if(selectedLoan == null || selectedLoan.isReturned()) {
            showAlert("Select a loan that is not returned");
            return;
        }

        loanDAO.returnLoan(selectedLoan.getLoanId());
        loadBooks();
        loadLoans();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
