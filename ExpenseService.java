package com.expensetracker.service;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExpenseService {
    private ExpenseDAO expenseDAO;

    public ExpenseService() {
        this.expenseDAO = new ExpenseDAO();
    }

    /**
     * Record a new expense.
     */
    public int recordExpense(Expense expense) throws Exception {
        // Validation
        if (expense.getUserId() <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        if (expense.getCategoryId() <= 0) {
            throw new IllegalArgumentException("Invalid category ID");
        }
        if (expense.getAmount() == null || expense.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (expense.getExpenseDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Expense date cannot be in the future");
        }

        return expenseDAO.addExpense(expense);
    }

    /**
     * Get an expense by ID.
     */
    public Expense getExpense(int expenseId) throws Exception {
        return expenseDAO.getExpenseById(expenseId);
    }

    /**
     * Get all expenses for a user.
     */
    public List<Expense> getAllUserExpenses(int userId) throws Exception {
        return expenseDAO.getExpensesByUser(userId);
    }

    /**
     * Get monthly expenses summary.
     */
    public MonthlyReport getMonthlyReport(int userId, YearMonth yearMonth) throws Exception {
        List<Expense> expenses = expenseDAO.getExpensesByMonth(userId, yearMonth);
        BigDecimal totalSpent = expenseDAO.getTotalSpendingByMonth(userId, yearMonth);

        // Group expenses by category
        Map<Integer, List<Expense>> expensesByCategory = expenses.stream()
                .collect(Collectors.groupingBy(Expense::getCategoryId));

        // Calculate spending per category
        Map<Integer, BigDecimal> spendingByCategory = new HashMap<>();
        for (int categoryId : expensesByCategory.keySet()) {
            BigDecimal categoryTotal = expensesByCategory.get(categoryId).stream()
                    .map(Expense::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            spendingByCategory.put(categoryId, categoryTotal);
        }

        return new MonthlyReport(yearMonth, totalSpent, spendingByCategory, expenses);
    }

    /**
     * Get expenses within a date range.
     */
    public List<Expense> getExpensesByDateRange(int userId, LocalDate startDate, LocalDate endDate) throws Exception {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
        return expenseDAO.getExpensesByUser(userId).stream()
                .filter(e -> !e.getExpenseDate().isBefore(startDate) && !e.getExpenseDate().isAfter(endDate))
                .collect(Collectors.toList());
    }

    /**
     * Update an expense.
     */
    public boolean updateExpense(Expense expense) throws Exception {
        if (expense.getId() <= 0) {
            throw new IllegalArgumentException("Invalid expense ID");
        }
        return expenseDAO.updateExpense(expense);
    }

    /**
     * Delete an expense.
     */
    public boolean deleteExpense(int expenseId, int userId) throws Exception {
        return expenseDAO.deleteExpense(expenseId, userId);
    }

    /**
     * Inner class for monthly report data.
     */
    public static class MonthlyReport {
        private YearMonth month;
        private BigDecimal totalSpent;
        private Map<Integer, BigDecimal> spendingByCategory;
        private List<Expense> expenses;

        public MonthlyReport(YearMonth month, BigDecimal totalSpent, 
                           Map<Integer, BigDecimal> spendingByCategory, 
                           List<Expense> expenses) {
            this.month = month;
            this.totalSpent = totalSpent;
            this.spendingByCategory = spendingByCategory;
            this.expenses = expenses;
        }

        // Getters
        public YearMonth getMonth() { return month; }
        public BigDecimal getTotalSpent() { return totalSpent; }
        public Map<Integer, BigDecimal> getSpendingByCategory() { return spendingByCategory; }
        public List<Expense> getExpenses() { return expenses; }
        
        public int getExpenseCount() { return expenses.size(); }
        
        public BigDecimal getAverageExpense() {
            if (expenses.isEmpty()) return BigDecimal.ZERO;
            return totalSpent.divide(BigDecimal.valueOf(expenses.size()), 2, java.math.RoundingMode.HALF_UP);
        }
    }
}
