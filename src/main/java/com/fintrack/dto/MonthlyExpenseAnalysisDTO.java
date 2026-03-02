package com.fintrack.dto;

import java.util.List;

public class MonthlyExpenseAnalysisDTO {
    private Long userId;
    private int month;
    private int year;
    private Double totalExpense;
    private List<ExpenseDTO> expenses;

    public MonthlyExpenseAnalysisDTO() {}

    public MonthlyExpenseAnalysisDTO(Long userId, int month, int year, Double totalExpense, List<ExpenseDTO> expenses) {
        this.userId = userId;
        this.month = month;
        this.year = year;
        this.totalExpense = totalExpense;
        this.expenses = expenses;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(Double totalExpense) {
        this.totalExpense = totalExpense;
    }

    public List<ExpenseDTO> getExpenses() {
        return expenses;
    }

    public void setExpenses(List<ExpenseDTO> expenses) {
        this.expenses = expenses;
    }
}
