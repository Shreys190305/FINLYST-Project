package com.finlyst.controller;

import com.finlyst.model.Budget;
import com.finlyst.repository.BudgetRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/budgets")
@CrossOrigin(origins = "http://localhost:3000")
public class BudgetController {
    
    private final BudgetRepository budgetRepository;
    
    public BudgetController(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }
    
    @PostMapping
    public ResponseEntity<Map<String, String>> addBudget(@RequestBody Budget budget) {
        budgetRepository.save(budget);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Budget added successfully");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public List<Budget> getUserBudgets(@PathVariable Long userId) {
        return budgetRepository.findByUserId(userId);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBudget(@PathVariable Long id) {
        budgetRepository.delete(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Budget deleted successfully");
        return ResponseEntity.ok(response);
    }
}