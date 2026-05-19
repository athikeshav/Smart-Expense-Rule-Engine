package org.example.service;

import org.example.model.Expense;
import org.example.rules.ExpenseRule;
import org.example.rules.FoodRule;
import org.example.rules.ShoppingRule;
import org.example.rules.TravelRule;

import java.util.List;

public class RuleEngineService
{
    private final List<ExpenseRule> rules;

    public RuleEngineService()
    {
        this.rules = List.of
                (
                        new TravelRule(),
                        new ShoppingRule(),
                        new FoodRule()
                );
    }

    public void categorizeExpense(List<Expense> expense)
    {
        for(Expense exp : expense)
        {
            rules.stream()
                    .filter(rule -> rule.matches(exp))
                    .findFirst()
                    .ifPresent(match -> exp.setCategory(match.getCategory()));
        }
    }
}
