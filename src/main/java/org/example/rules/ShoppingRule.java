package org.example.rules;

import org.example.model.Category;
import org.example.model.Expense;

public class ShoppingRule implements ExpenseRule
{

    @Override
    public boolean matches(Expense expense) {
        String desc = expense.getDescription().toLowerCase();
        return (desc.contains("amazon") || desc.contains("shopping"));
    }

    @Override
    public Category getCategory() {
        return Category.SHOPPING;
    }
}
