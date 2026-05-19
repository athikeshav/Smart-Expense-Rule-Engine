# 🪙 Smart Expense Rule Engine & Analytics System

A smart financial processing tool that automatically reads raw bank transaction files, categorizes spending, and flags suspicious activity like accidental merchant double-charges or overspending.

---

## 🎯 High-Level Overview (For Everyone)

Imagine you download your monthly bank statement, but it is just a messy list of text lines, dates, and numbers. Categorizing it manually to figure out where your money went takes hours.

This software behaves like an **Automated Personal Accountant**:
1. **The Scanner:** It reads your raw transaction file (CSV format).
2. **The Decision Engine:** It automatically looks at description keywords (like "Swiggy" or "Amazon") and stamps them with accurate labels like `FOOD`, `SHOPPING`, or `TRAVEL`.
3. **The Fraud & Diet Guard:** It monitors your file for anomalies. If a store accidentally swipes your card twice for the exact same amount on the same day, it flags a `Duplicate Charge Warning`. If you order delivery food too many times in a single day, it alerts you of a `Food Binge Day`.
4. **The Report Printer:** It crunches the final numbers and prints a beautiful, clean summary text dashboard showing your total spending, averages, and dynamic alerts.

---

## 🏗️ Technical Architecture Deep-Dive (For Developers)

This application is built using a highly structured, decoupled, test-driven **Layered Architecture Pattern** in Java 17. It avoids monolithic bloat by enforcing explicit Separation of Concerns across six distinct modules:

```text
src/
 ├── main/java/org/example/
 │    ├── app/          # Core Orchestrator (Main entry point)
 │    ├── model/        # Domain Entities & Enums (Expense, Category)
 │    ├── parser/       # I/O Boundary (CSV Data Extraction Layer)
 │    ├── rules/        # Behavioral Classifiers (Strategy Pattern Implementations)
 │    └── service/      # Algorithmic Business Logic & Security Enforcements
 └── test/java/org/example/
      └── service/      # Automated Testing Infrastructure (JUnit 5)