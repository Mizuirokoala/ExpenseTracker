package main.java.pl.mizuirokoala.expensetracker.repository;

import main.java.pl.mizuirokoala.expensetracker.model.Expense;

import java.util.ArrayList;
import java.util.List;

public class InMemoryExpenseRepository implements ExpenseRepository {
    private final List<Expense> expenses = new ArrayList<>();
}

