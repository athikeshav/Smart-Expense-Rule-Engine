package org.example.service;

import org.example.model.Expense;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private final List<Expense> masterExpenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        validateExpense(expense);
        masterExpenses.add(expense);
    }

    public void loadExpenses(List<Expense> expenses) {
        for (Expense e : expenses) {
            addExpense(e);
        }
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(masterExpenses);
    }

    private void validateExpense(Expense expense) {
        if (expense.getAmount() <= 0) {
            throw new IllegalArgumentException("Expense amount must be greater than zero. Found: " + expense.getAmount());
        }
        if (expense.getDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Expense date cannot be in the future. Found: " + expense.getDate());
        }
        if (expense.getDescription() == null || expense.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("Expense description cannot be empty.");
        }
    }
}