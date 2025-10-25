package com.finlyst.controller;

import com.finlyst.model.FinancialGoal;
import com.finlyst.repository.FinancialGoalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/goals")
@CrossOrigin(origins = "http://localhost:3000")
public class FinancialGoalController {
    
    private final FinancialGoalRepository goalRepository;
    
    public FinancialGoalController(FinancialGoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }
    
    @PostMapping
    public ResponseEntity<Map<String, String>> addGoal(@RequestBody FinancialGoal goal) {
        goalRepository.save(goal);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Financial goal added successfully");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public List<FinancialGoal> getUserGoals(@PathVariable Long userId) {
        return goalRepository.findByUserId(userId);
    }
    
    @PutMapping("/{id}/current-amount")
    public ResponseEntity<Map<String, String>> updateCurrentAmount(@PathVariable Long id, 
                                                                 @RequestBody Map<String, BigDecimal> request) {
        BigDecimal currentAmount = request.get("currentAmount");
        goalRepository.updateCurrentAmount(id, currentAmount);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Current amount updated successfully");
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteGoal(@PathVariable Long id) {
        goalRepository.delete(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Financial goal deleted successfully");
        return ResponseEntity.ok(response);
    }
}