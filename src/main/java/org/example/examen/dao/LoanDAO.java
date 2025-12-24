package org.example.examen.dao;

import org.example.examen.model.Loan;
import java.util.List;

public interface LoanDAO {
    void insertLoan(Loan loan);
    void returnLoan(int loanId);
    List<Loan> findAll();
}