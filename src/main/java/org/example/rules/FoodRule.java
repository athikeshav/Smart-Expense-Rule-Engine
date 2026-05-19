package org.example.rules;

import org.example.model.Category;
import org.example.model.Expense;


public class FoodRule implements ExpenseRule
{

    @Override
    public boolean matches(Expense expense) {
        String desc = expense.getDescription().toLowerCase();
        return (desc.contains("swiggy") || desc.contains("food") || desc.contains("zomato"));
    }

    @Override
    public Category getCategory() {
        return Category.FOOD;
    }
}
