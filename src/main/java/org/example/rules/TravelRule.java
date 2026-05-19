package org.example.rules;

import org.example.model.Category;
import org.example.model.Expense;

public class TravelRule implements ExpenseRule
{

    @Override
    public boolean matches(Expense expense) {
        String desc = expense.getDescription().toLowerCase();
        return (desc.contains("bus") || desc.contains("travel"));
    }

    @Override
    public Category getCategory() {
        return Category.TRAVEL;
    }
}
