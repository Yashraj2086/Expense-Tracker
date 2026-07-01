package com.expensetracker;

import com.expensetracker.model.Expense;
import com.expensetracker.model.Category;
import com.expensetracker.model.Budget;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.ReportService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

/**
 * Example usage of the Expense Tracker application.
 * This demonstrates how to use the services to record expenses,
 * generate reports, and check budget alerts.
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Initialize services
            ExpenseService expenseService = new ExpenseService();
            ReportService reportService = new ReportService();

            System.out.println("=== Expense Tracker Application ===\n");

            // Example 1: Record some expenses
            System.out.println("1. Recording expenses...");
            recordSampleExpenses(expenseService);

            // Example 2: Get monthly report
            System.out.println("\n2. Generating monthly report...");
            getMonthlyReportExample(expenseService);

            // Example 3: Check budget alerts
            System.out.println("\n3. Checking budget alerts...");
            checkBudgetAlertsExample(reportService);

            // Example 4: Get expenses by date range
            System.out.println("\n4. Getting expenses by date range...");
            getExpensesByRangeExample(expenseService);

        } catch (Exception e) {
            System.err.println("Error in application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Example: Record sample expenses
     */
    private static void recordSampleExpenses(ExpenseService expenseService) throws Exception {
        // Expense 1: Groceries
        Expense expense1 = new Expense();
        expense1.setUserId(1);
        expense1.setCategoryId(1);
        expense1.setAmount(new BigDecimal("1500.00"));
        expense1.setDescription("Weekly groceries from supermarket");
        expense1.setExpenseDate(LocalDate.of(2024, 1, 10));
        
        int id1 = expenseService.recordExpense(expense1);
        System.out.println("✓ Recorded expense (ID: " + id1 + ") - Groceries: ₹1500.00");

        // Expense 2: Dining
        Expense expense2 = new Expense();
        expense2.setUserId(1);
        expense2.setCategoryId(2);
        expense2.setAmount(new BigDecimal("800.00"));
        expense2.setDescription("Lunch at restaurant");
        expense2.setExpenseDate(LocalDate.of(2024, 1, 12));
        
        int id2 = expenseService.recordExpense(expense2);
        System.out.println("✓ Recorded expense (ID: " + id2 + ") - Dining: ₹800.00");

        // Expense 3: Entertainment
        Expense expense3 = new Expense();
        expense3.setUserId(1);
        expense3.setCategoryId(3);
        expense3.setAmount(new BigDecimal("600.00"));
        expense3.setDescription("Movie tickets and snacks");
        expense3.setExpenseDate(LocalDate.of(2024, 1, 15));
        
        int id3 = expenseService.recordExpense(expense3);
        System.out.println("✓ Recorded expense (ID: " + id3 + ") - Entertainment: ₹600.00");

        // Expense 4: Transport
        Expense expense4 = new Expense();
        expense4.setUserId(1);
        expense4.setCategoryId(4);
        expense4.setAmount(new BigDecimal("500.00"));
        expense4.setDescription("Uber and taxi rides");
        expense4.setExpenseDate(LocalDate.of(2024, 1, 18));
        
        int id4 = expenseService.recordExpense(expense4);
        System.out.println("✓ Recorded expense (ID: " + id4 + ") - Transport: ₹500.00");

        // Expense 5: Healthcare
        Expense expense5 = new Expense();
        expense5.setUserId(1);
        expense5.setCategoryId(5);
        expense5.setAmount(new BigDecimal("1200.00"));
        expense5.setDescription("Doctor visit and medicines");
        expense5.setExpenseDate(LocalDate.of(2024, 1, 20));
        
        int id5 = expenseService.recordExpense(expense5);
        System.out.println("✓ Recorded expense (ID: " + id5 + ") - Healthcare: ₹1200.00");
    }

    /**
     * Example: Generate and display monthly report
     */
    private static void getMonthlyReportExample(ExpenseService expenseService) throws Exception {
        YearMonth month = YearMonth.of(2024, 1);
        ExpenseService.MonthlyReport report = expenseService.getMonthlyReport(1, month);

        System.out.println("\n--- Monthly Report for " + month + " ---");
        System.out.println("Total Spent: ₹" + report.getTotalSpent());
        System.out.println("Number of Expenses: " + report.getExpenseCount());
        System.out.println("Average Expense: ₹" + report.getAverageExpense());

        System.out.println("\nBreakdown by Category:");
        report.getSpendingByCategory().forEach((categoryId, amount) ->
            System.out.println("  Category " + categoryId + ": ₹" + amount)
        );

        System.out.println("\nDetailed Expenses:");
        report.getExpenses().forEach(e ->
            System.out.println("  - " + e.getExpenseDate() + " | ₹" + e.getAmount() + " | " + e.getDescription())
        );
    }

    /**
     * Example: Check budget alerts
     */
    private static void checkBudgetAlertsExample(ReportService reportService) throws Exception {
        // Create sample budgets
        Budget budget1 = new Budget(1, null, "2024-01", new BigDecimal("10000.00"), 80);
        Budget budget2 = new Budget(1, 1, "2024-01", new BigDecimal("3000.00"), 80);

        System.out.println("\n--- Budget Alert Check ---");
        
        try {
            ReportService.BudgetAlert alert1 = reportService.checkBudgetAlert(budget1, 1);
            System.out.println("\nOverall Budget Alert:");
            System.out.println("  Limit: ₹" + alert1.getBudget().getLimitAmount());
            System.out.println("  Spent: ₹" + alert1.getSpent());
            System.out.println("  Remaining: ₹" + alert1.getRemaining());
            System.out.println("  Usage: " + String.format("%.1f%%", alert1.getPercentageUsed()));
            System.out.println("  Status: " + alert1.getStatus());
        } catch (Exception e) {
            System.out.println("  (No budget data available yet)");
        }
    }

    /**
     * Example: Get expenses by date range
     */
    private static void getExpensesByRangeExample(ExpenseService expenseService) throws Exception {
        LocalDate startDate = LocalDate.of(2024, 1, 1);
        LocalDate endDate = LocalDate.of(2024, 1, 31);

        List<Expense> expenses = expenseService.getExpensesByDateRange(1, startDate, endDate);

        System.out.println("\n--- Expenses from " + startDate + " to " + endDate + " ---");
        System.out.println("Total expenses found: " + expenses.size());
        
        if (!expenses.isEmpty()) {
            System.out.println("\nDetails:");
            BigDecimal total = BigDecimal.ZERO;
            for (Expense e : expenses) {
                System.out.println("  " + e.getExpenseDate() + " | ₹" + e.getAmount() + " | " + e.getDescription());
                total = total.add(e.getAmount());
            }
            System.out.println("\nTotal for period: ₹" + total);
        }
    }
}
