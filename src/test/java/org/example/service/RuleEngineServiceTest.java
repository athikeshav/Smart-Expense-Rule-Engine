package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RuleEngineServiceTest {

    @Test
    void categorizeExpenseTest()
    {
        RuleEngineService rule = new RuleEngineService();
        Expense foodExpense = new Expense(LocalDate.parse("2026-05-12"), 500.0, "dinner via Swiggy");
        List<Expense> testRule = List.of(foodExpense);

        rule.categorizeExpense(testRule);
        assertEquals(Category.FOOD, foodExpense.getCategory());
    }
}