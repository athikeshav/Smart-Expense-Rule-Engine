package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuspiciousSpendingDetectorTest
{
    private final SuspiciousSpendingDetector detector = new SuspiciousSpendingDetector();

    @Test
    void shouldDetectDuplicateTransactions() {
        LocalDate date = LocalDate.now();
        Expense original = new Expense(date, 4500.0, "Swiggy Food Order");
        Expense duplicate = new Expense(date, 4500.0, "Swiggy Food Order");
        Expense unique = new Expense(date, 1200.0, "Uber Ride");

        List<Expense> expenses = List.of(original, duplicate, unique);

        List<Expense> result = detector.detectDuplicateTransactions(expenses);

        assertEquals(2, result.size(), "Should flag exactly 2 expenses as duplicates");
        assertTrue(result.contains(original));
        assertTrue(result.contains(duplicate));
    }

    @Test
    void shouldDetectSuspiciousFoodOrders() {
        LocalDate date = LocalDate.now();

        Expense order1 = new Expense(date, 300.0, "Breakfast");
        order1.setCategory(Category.FOOD);
        Expense order2 = new Expense(date, 500.0, "Lunch");
        order2.setCategory(Category.FOOD);
        Expense order3 = new Expense(date, 700.0, "Dinner");
        order3.setCategory(Category.FOOD);

        Expense travel = new Expense(date, 200.0, "Bus");
        travel.setCategory(Category.TRAVEL);

        List<Expense> expenses = List.of(order1, order2, order3, travel);

        List<Expense> result = detector.detectSuspiciousFoodOrders(expenses);

        assertEquals(3, result.size(), "Should grab all 3 food orders because they happened on the same day");
        assertFalse(result.contains(travel), "Should not flag the travel expense");
    }
}