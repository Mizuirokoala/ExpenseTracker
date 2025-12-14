package main.java.pl.mizuirokoala.expensetracker.service;

import main.java.pl.mizuirokoala.expensetracker.model.Expense;
import main.java.pl.mizuirokoala.expensetracker.repository.ExpenseRepository;

public class ExpenseService {
    private final ExpenseRepository repository;

    public void addExpense(Expense expense) {
        validate(expense);
        repository.save(expense);
    }
}
