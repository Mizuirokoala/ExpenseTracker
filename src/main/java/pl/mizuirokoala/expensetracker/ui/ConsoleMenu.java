package main.java.pl.mizuirokoala.expensetracker.ui;

import main.java.pl.mizuirokoala.expensetracker.model.Expense;
import main.java.pl.mizuirokoala.expensetracker.repository.InMemoryExpenseRepository;
import main.java.pl.mizuirokoala.expensetracker.service.ExpenseService;

public class ConsoleMenu {

    private final ExpenseService expenseService;
    private final ConsoleInputHandler inputHandler;

    public ConsoleMenu() {
        this.expenseService = new ExpenseService(new InMemoryExpenseRepository());
        this.inputHandler = new ConsoleInputHandler();
    }

    public void start() {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = inputHandler.readInt();

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> showAllExpenses();
                case 0 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void addExpense() {
        Expense expense = inputHandler.readExpense();
        expenseService.addExpense(expense);
    }

    private void showAllExpenses() {
        expenseService.getAllExpenses()
                .forEach(System.out::println);
    }
}
