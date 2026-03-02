package com.fintrack.controller;

import com.fintrack.dto.ExpenseDTO;
import com.fintrack.dto.MonthlyExpenseAnalysisDTO;
import com.fintrack.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @PostMapping
    public ResponseEntity<ExpenseDTO> createExpense(@Valid @RequestBody ExpenseDTO expenseDTO) {
        ExpenseDTO createdExpense = expenseService.createExpense(expenseDTO);
        return new ResponseEntity<>(createdExpense, HttpStatus.CREATED);
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<List<ExpenseDTO>> bulkImportExpenses(@Valid @RequestBody List<ExpenseDTO> expenseDTOs) {
        List<ExpenseDTO> importedExpenses = expenseService.bulkImportExpenses(expenseDTOs);
        return new ResponseEntity<>(importedExpenses, HttpStatus.CREATED);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseDTO>> getExpensesByUserId(@PathVariable Long userId) {
        List<ExpenseDTO> expenses = expenseService.getExpensesByUserId(userId);
        return ResponseEntity.ok(expenses);
    }
    
    @GetMapping("/analysis")
    public ResponseEntity<MonthlyExpenseAnalysisDTO> getMonthlyAnalysis(
            @RequestParam Long userId,
            @RequestParam int month,
            @RequestParam int year) {
        MonthlyExpenseAnalysisDTO analysis = expenseService.getMonthlyAnalysis(userId, month, year);
        return ResponseEntity.ok(analysis);
    }
}
