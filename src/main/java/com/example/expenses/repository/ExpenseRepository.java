package com.example.expenses.repository;

import com.example.expenses.entity.Expense;
import com.example.expenses.entity.ExpenseByCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {

    @Query(value = "SELECT category, SUM(amount) as amount from expenses GROUP BY category", nativeQuery = true)
    List<ExpenseByCategory> getExpenseByCategory();

}
