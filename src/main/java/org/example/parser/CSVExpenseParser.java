package org.example.parser;

import org.example.model.Expense;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVExpenseParser {

    public List<Expense> parse(String filePath) {
        List<Expense> expenses = new ArrayList<>();

        // Using try-with-resources automatically closes the file reader even if errors occur
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                // Skip the header row
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] tokens = line.split(",");
                if (tokens.length < 3) continue;

                LocalDate date = LocalDate.parse(tokens[0].trim());
                double amount = Double.parseDouble(tokens[1].trim());
                String description = tokens[2].trim();

                expenses.add(new Expense(date, amount, description));
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading CSV file: " + filePath, e);
        }

        return expenses;
    }
}