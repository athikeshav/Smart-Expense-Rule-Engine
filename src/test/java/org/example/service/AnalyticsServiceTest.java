package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AnalyticsServiceTest {

    @Test
    void shouldCalculateAnalyticsCorrectly() {
        // Arrange
        AnalyticsService analyticsService = new AnalyticsService();

        Expense e1 = new Expense(LocalDate.now(), 100.0, "Lunch");
        e1.setCategory(Category.FOOD);

        Expense e2 = new Expense(LocalDate.now(), 200.0, "Dinner");
        e2.setCategory(Category.FOOD);

        Expense e3 = new Expense(LocalDate.now(), 1200.0, "Train Ticket");
        e3.setCategory(Category.TRAVEL);

        List<Expense> expenses = List.of(e1, e2, e3);

        // Act
        double total = analyticsService.calculateTotalExpense(expenses);
        double average = analyticsService.calculateAverageExpense(expenses);
        Map<Category, Double> totalsByCategory = analyticsService.calculateTotalsByCategory(expenses);

        // Assert
        assertEquals(1500.0, total, "Total should be 1500.0");
        assertEquals(500.0, average, "Average should be 500.0");
        assertEquals(300.0, totalsByCategory.get(Category.FOOD), "Food total should be 300.0");
        assertEquals(1200.0, totalsByCategory.get(Category.TRAVEL), "Travel total should be 1200.0");
    }
}