package main.java.pl.mizuirokoala.expensetracker.ui;

import main.java.pl.mizuirokoala.expensetracker.model.Category;
import main.java.pl.mizuirokoala.expensetracker.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleInputHandler {

    private final Scanner scanner = new Scanner(System.in);

    public Expense readExpense() {
        BigDecimal amount = readAmount();
        Category category = readCategory();
        String description = readDescription();

        return new Expense(amount, category, LocalDate.now(), description);
    }
}