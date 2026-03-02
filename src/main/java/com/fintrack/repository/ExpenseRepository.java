package com.fintrack.repository;

import com.fintrack.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUserId(Long userId);
    
    @Query("SELECT e FROM Expense e WHERE e.user.id = :userId AND YEAR(e.date) = :year AND MONTH(e.date) = :month")
    List<Expense> findByUserIdAndMonthAndYear(@Param("userId") Long userId, 
                                               @Param("month") int month, 
                                               @Param("year") int year);
    
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND YEAR(e.date) = :year AND MONTH(e.date) = :month")
    Double getTotalExpenseByUserIdAndMonthAndYear(@Param("userId") Long userId, 
                                                   @Param("month") int month, 
                                                   @Param("year") int year);
}
