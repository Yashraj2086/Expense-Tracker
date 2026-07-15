package com.expensetracker.service;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Budget;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class ReportService {
    private ExpenseDAO expenseDAO;

    public ReportService() {
        this.expenseDAO = new ExpenseDAO();
    }

    /**
     * Inner class for budget alert.
     */
    public static class BudgetAlert {
        private Budget budget;
        private BigDecimal spent;
        private BigDecimal remaining;
        private double percentageUsed;
        private boolean alertTriggered;

        public BudgetAlert(Budget budget, BigDecimal spent) {
            this.budget = budget;
            this.spent = spent;
            this.remaining = budget.getLimitAmount().subtract(spent);
            this.percentageUsed = spent.doubleValue() / budget.getLimitAmount().doubleValue() * 100;
            this.alertTriggered = percentageUsed >= budget.getAlertPercentage();
        }

        public Budget getBudget() { return budget; }
        public BigDecimal getSpent() { return spent; }
        public BigDecimal getRemaining() { return remaining; }
        public double getPercentageUsed() { return percentageUsed; }
        public boolean isAlertTriggered() { return alertTriggered; }
        public String getStatus() {
            if (spent.compareTo(budget.getLimitAmount()) > 0) {
                return "EXCEEDED";
            } else if (alertTriggered) {
                return "WARNING";
            }
            return "OK";
        }
    }

    /**
     * Check budget against spending and generate alert if threshold exceeded.
     */
    public BudgetAlert checkBudgetAlert(Budget budget, int userId) throws Exception {
        YearMonth yearMonth = YearMonth.parse(budget.getMonth());
        BigDecimal spent = expenseDAO.getTotalSpendingByMonth(userId, yearMonth);
        return new BudgetAlert(budget, spent);
    }

    /**
     * Get all alerts for a user in a month.
     */
    public List<BudgetAlert> getMonthlyAlerts(List<Budget> budgets, int userId) throws Exception {
        List<BudgetAlert> alerts = new ArrayList<>();
        for (Budget budget : budgets) {
            BudgetAlert alert = checkBudgetAlert(budget, userId);
            alerts.add(alert);
        }
        return alerts;
    }

    /**
     * Generate monthly spending report.
     */
    public MonthlySpendingReport generateMonthlyReport(ExpenseService.MonthlyReport expenseReport) {
        return new MonthlySpendingReport(expenseReport);
    }

    /**
     * Inner class for monthly spending report.
     */
    public static class MonthlySpendingReport {
        private ExpenseService.MonthlyReport expenseReport;

        public MonthlySpendingReport(ExpenseService.MonthlyReport expenseReport) {
            this.expenseReport = expenseReport;
        }

        public ExpenseService.MonthlyReport getExpenseReport() { return expenseReport; }

        public String generateSummary() {
            StringBuilder summary = new StringBuilder();
            summary.append("=== Monthly Spending Report ===\n");
            summary.append("Month: ").append(expenseReport.getMonth()).append("\n");
            summary.append("Total Spent: ₹").append(expenseReport.getTotalSpent()).append("\n");
            summary.append("Number of Expenses: ").append(expenseReport.getExpenseCount()).append("\n");
            summary.append("Average Expense: ₹").append(expenseReport.getAverageExpense()).append("\n");
            return summary.toString();
        }

        public String getCategoryBreakdown() {
            StringBuilder breakdown = new StringBuilder();
            breakdown.append("=== Spending by Category ===\n");
            expenseReport.getSpendingByCategory().forEach((categoryId, amount) ->
                breakdown.append("Category ").append(categoryId).append(": ₹").append(amount).append("\n")
            );
            return breakdown.toString();
        }
    }
}
