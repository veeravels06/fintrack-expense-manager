package com.fintrack.service;

import com.fintrack.dto.ExpenseDTO;
import com.fintrack.dto.MonthlyExpenseAnalysisDTO;
import com.fintrack.entity.Category;
import com.fintrack.entity.Expense;
import com.fintrack.entity.User;
import com.fintrack.repository.CategoryRepository;
import com.fintrack.repository.ExpenseRepository;
import com.fintrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        User user = userRepository.findById(expenseDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Category category = categoryRepository.findById(expenseDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        Expense expense = new Expense();
        expense.setAmount(expenseDTO.getAmount());
        expense.setDescription(expenseDTO.getDescription());
        expense.setDate(expenseDTO.getDate());
        expense.setUser(user);
        expense.setCategory(category);
        
        Expense savedExpense = expenseRepository.save(expense);
        return convertToDTO(savedExpense);
    }
    
    public List<ExpenseDTO> bulkImportExpenses(List<ExpenseDTO> expenseDTOs) {
        return expenseDTOs.stream()
                .map(this::createExpense)
                .collect(Collectors.toList());
    }
    
    public List<ExpenseDTO> getExpensesByUserId(Long userId) {
        return expenseRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MonthlyExpenseAnalysisDTO getMonthlyAnalysis(Long userId, int month, int year) {
        List<Expense> expenses = expenseRepository.findByUserIdAndMonthAndYear(userId, month, year);
        Double totalExpense = expenseRepository.getTotalExpenseByUserIdAndMonthAndYear(userId, month, year);
        
        if (totalExpense == null) {
            totalExpense = 0.0;
        }
        
        List<ExpenseDTO> expenseDTOs = expenses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new MonthlyExpenseAnalysisDTO(userId, month, year, totalExpense, expenseDTOs);
    }
    
    private ExpenseDTO convertToDTO(Expense expense) {
        return new ExpenseDTO(expense.getId(), expense.getAmount(), 
                            expense.getDescription(), expense.getDate(),
                            expense.getUser().getId(), expense.getCategory().getId());
    }
}
