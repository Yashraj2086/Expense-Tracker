package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

/**
 * REST Controller for Expense API endpoints.
 * 
 * Note: This is a template for use with a web framework like Spring Boot.
 * For Spring Boot, add @RestController, @RequestMapping, @GetMapping, etc. annotations.
 * 
 * Example endpoints (with Spring Boot):
 * POST   /api/expenses - Add new expense
 * GET    /api/expenses/{id} - Get expense by ID
 * GET    /api/expenses - Get all user expenses
 * PUT    /api/expenses/{id} - Update expense
 * DELETE /api/expenses/{id} - Delete expense
 * GET    /api/reports/monthly - Get monthly report
 */
public class ExpenseController {
    private ExpenseService expenseService;

    public ExpenseController() {
        this.expenseService = new ExpenseService();
    }

    /**
     * Add a new expense
     * POST /api/expenses
     */
    public Map<String, Object> addExpense(int userId, int categoryId, BigDecimal amount, 
                                          String description, String expenseDateStr) {
        Map<String, Object> response = new HashMap<>();
        try {
            Expense expense = new Expense();
            expense.setUserId(userId);
            expense.setCategoryId(categoryId);
            expense.setAmount(amount);
            expense.setDescription(description);
            expense.setExpenseDate(LocalDate.parse(expenseDateStr));

            int expenseId = expenseService.recordExpense(expense);
            response.put("success", true);
            response.put("message", "Expense recorded successfully");
            response.put("expenseId", expenseId);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Get expense by ID
     * GET /api/expenses/{id}
     */
    public Map<String, Object> getExpense(int expenseId) {
        Map<String, Object> response = new HashMap<>();
        try {
            Expense expense = expenseService.getExpense(expenseId);
            if (expense != null) {
                response.put("success", true);
                response.put("expense", expense);
            } else {
                response.put("success", false);
                response.put("error", "Expense not found");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Get all expenses for a user
     * GET /api/expenses?userId=1
     */
    public Map<String, Object> getUserExpenses(int userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("success", true);
            response.put("expenses", expenseService.getAllUserExpenses(userId));
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Update an expense
     * PUT /api/expenses/{id}
     */
    public Map<String, Object> updateExpense(int expenseId, int userId, int categoryId, 
                                            BigDecimal amount, String description, 
                                            String expenseDateStr) {
        Map<String, Object> response = new HashMap<>();
        try {
            Expense expense = new Expense();
            expense.setId(expenseId);
            expense.setUserId(userId);
            expense.setCategoryId(categoryId);
            expense.setAmount(amount);
            expense.setDescription(description);
            expense.setExpenseDate(LocalDate.parse(expenseDateStr));

            boolean updated = expenseService.updateExpense(expense);
            if (updated) {
                response.put("success", true);
                response.put("message", "Expense updated successfully");
            } else {
                response.put("success", false);
                response.put("error", "Failed to update expense");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Delete an expense
     * DELETE /api/expenses/{id}
     */
    public Map<String, Object> deleteExpense(int expenseId, int userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            boolean deleted = expenseService.deleteExpense(expenseId, userId);
            if (deleted) {
                response.put("success", true);
                response.put("message", "Expense deleted successfully");
            } else {
                response.put("success", false);
                response.put("error", "Failed to delete expense");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Get monthly report
     * GET /api/reports/monthly?userId=1&month=2024-01
     */
    public Map<String, Object> getMonthlyReport(int userId, String monthStr) {
        Map<String, Object> response = new HashMap<>();
        try {
            YearMonth month = YearMonth.parse(monthStr);
            ExpenseService.MonthlyReport report = expenseService.getMonthlyReport(userId, month);

            response.put("success", true);
            response.put("month", report.getMonth());
            response.put("totalSpent", report.getTotalSpent());
            response.put("expenseCount", report.getExpenseCount());
            response.put("averageExpense", report.getAverageExpense());
            response.put("spendingByCategory", report.getSpendingByCategory());
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }

    /**
     * Get expenses by date range
     * GET /api/expenses/range?userId=1&startDate=2024-01-01&endDate=2024-01-31
     */
    public Map<String, Object> getExpensesByDateRange(int userId, String startDateStr, String endDateStr) {
        Map<String, Object> response = new HashMap<>();
        try {
            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);
            response.put("success", true);
            response.put("expenses", expenseService.getExpensesByDateRange(userId, startDate, endDate));
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        return response;
    }
}
