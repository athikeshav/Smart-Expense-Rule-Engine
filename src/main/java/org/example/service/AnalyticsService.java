package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class AnalyticsService
{
    public double calculateTotalExpense(List<Expense> expense)
    {
        return expense.stream()
                    .mapToDouble(Expense::getAmount)
                    .sum();
    }

    public double calculateAverageExpense(List<Expense> expense)
    {
        return expense.stream()
                .mapToDouble(Expense::getAmount)
                .average()
                .orElse(0.0);
    }

    public Optional<Expense> findHighestExpense(List<Expense> expense)
    {
        return expense.stream()
                .max(Comparator.comparingDouble(Expense::getAmount));
    }

    public List<Expense> findTop3Expense(List<Expense> expense)
    {
        return expense.stream()
                .sorted(Comparator.comparingDouble(Expense::getAmount).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }

    public Map<Category,Double> calculateTotalsByCategory(List<Expense> expense)
    {
        return expense.stream()
                .collect(Collectors.groupingBy(Expense::getCategory,Collectors.summingDouble(Expense::getAmount)));
    }
}
