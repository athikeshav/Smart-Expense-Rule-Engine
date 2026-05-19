package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;

import java.util.List;
import java.util.stream.Collectors;

public class SuspiciousSpendingDetector
{
    public List<Expense> detectExpenseAboveThreshold(List<Expense> expense, double maxAmount)
    {
        return expense.stream()
                .filter(items -> items.getAmount()>maxAmount)
                .collect(Collectors.toList());
    }

    public List<Expense> detectDuplicateTransactions(List<Expense> expense)
    {
        return expense.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getDate().toString() + "-" + e.getAmount() + "-" + e.getDescription().toLowerCase())
                        )
                .values()
                .stream()
                .filter(list -> list.size()>1)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public List<Expense> detectSuspiciousFoodOrders(List<Expense> expenses)
    {
        return expenses.stream()
                .filter(list -> list.getCategory()== Category.FOOD)
                .collect(Collectors.groupingBy(Expense::getDate))
                .values()
                .stream()
                .filter(list -> list.size()>2)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }
}
