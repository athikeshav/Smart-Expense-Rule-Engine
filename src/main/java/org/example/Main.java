package org.example;

import org.example.model.Expense;
import org.example.parser.CSVExpenseParser;
import org.example.service.ExpenseService;
import org.example.service.RuleEngineService;
import org.example.service.ReportService;

import java.io.FileNotFoundException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("=============================================");
        System.out.println("         SMART EXPENSE RULE ENGINE    ");
        System.out.println("=============================================\n");
        CSVExpenseParser parser = new CSVExpenseParser();
        ExpenseService expenseService = new ExpenseService();
        RuleEngineService ruleEngine = new RuleEngineService();
        ReportService reportService = new ReportService();

        try {
            String csvFilePath = "src/expenses.csv";
            System.out.println("[INFO] Reading records from: " + csvFilePath);
            List<Expense> rawExpenses = parser.parse(csvFilePath);

            System.out.println("[INFO] Validating and loading expenses into memory...");
            expenseService.loadExpenses(rawExpenses);

            List<Expense> securedExpenses = expenseService.getAllExpenses();
            System.out.println("[INFO] Executing smart categorization engine rules...");
            ruleEngine.categorizeExpense(securedExpenses);

            String reportPath = "monthly_summary_report.txt";
            System.out.println("[INFO] Compiling and exporting report to: " + reportPath);
            reportService.generateAndExportReport(securedExpenses, reportPath);

            System.out.println("\n=============================================");
            System.out.println(" SUCCESS: Pipeline executed! ");
            System.out.println("=============================================");

        } catch (IllegalArgumentException e) {
            System.err.println("[VALIDATION FAILED] Data anomaly blocked application: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("[CRITICAL ERROR] Pipeline failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
