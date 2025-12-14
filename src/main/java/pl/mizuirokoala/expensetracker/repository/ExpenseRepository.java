package main.java.pl.mizuirokoala.expensetracker.repository;

import main.java.pl.mizuirokoala.expensetracker.model.Expense;

import java.util.List;

public interface ExpenseRepository {
    void save(Expense expense);
    List<Expense> findAll();
}

