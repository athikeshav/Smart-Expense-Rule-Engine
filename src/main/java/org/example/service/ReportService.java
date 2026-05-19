package org.example.service;

import org.example.model.Category;
import org.example.model.Expense;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ReportService
{
    private final AnalyticsService analyticsService = new AnalyticsService();
    private final SuspiciousSpendingDetector detector = new SuspiciousSpendingDetector();

    public void generateAndExportReport(List<Expense> expenses, String filePath)
    {
        double total = analyticsService.calculateTotalExpense(expenses);
        double average = analyticsService.calculateAverageExpense(expenses);
        Map<Category, Double> categoryTotals = analyticsService.calculateTotalsByCategory(expenses);

        List<Expense> duplicates = detector.detectDuplicateTransactions(expenses);
        List<Expense> bingeFood = detector.detectSuspiciousFoodOrders(expenses);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("==========================================\n");
            writer.write("        MONTHLY EXPENSE SUMMARY REPORT     \n");
            writer.write("==========================================\n");
            writer.write("Total Spending   : $" + total + "\n");
            writer.write("Average Spending : $" + average + "\n\n");

            writer.write("------------------------------------------\n");
            writer.write("BREAKDOWN BY CATEGORY:\n");

            // Loop through your map to print totals
            for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
                writer.write("- " + entry.getKey() + ": $" + entry.getValue() + "\n");
            }
            writer.write("\n");

            writer.write("------------------------------------------\n");
            writer.write("⚠️ SUSPICIOUS ACTIVITY DETECTED:\n");

            if (duplicates.isEmpty() && bingeFood.isEmpty()) {
                writer.write("No suspicious activity detected. Clean account!\n");
            } else {
                if (!duplicates.isEmpty()) {
                    writer.write("[WARNING] Double charges / Duplicate transactions detected: " + duplicates.size() + " items flag.\n");
                }
                if (!bingeFood.isEmpty()) {
                    writer.write("[WARNING] Potential food spending binge days detected.\n");
                }
            }

            writer.write("==========================================\n");

        } catch (IOException e) {
            throw new RuntimeException("Failed to write report to file: " + filePath, e);
        }
    }
}
