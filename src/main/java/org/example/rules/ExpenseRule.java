package org.example.rules;

import org.example.model.Category;
import org.example.model.Expense;

public interface ExpenseRule
{
    boolean matches(Expense expense);
    Category getCategory();
}
