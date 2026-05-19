package org.example.parser;

import org.example.model.Expense;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CSVExpenseParserTest
{
    @Test
    void shouldParseValidCSV() {
        CSVExpenseParser parser = new CSVExpenseParser();
        String filePath = "src/test/java/org/example/parser/csvTest.csv";
        List<Expense> expenses = parser.parse(filePath);

        assertNotNull(expenses, "The returned list should not be null");
        assertFalse(expenses.isEmpty(), "The list should contain parsed expenses");

        expenses.forEach(System.out::println);
    }
}