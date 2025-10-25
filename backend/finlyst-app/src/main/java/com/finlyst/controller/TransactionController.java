package com.finlyst.controller;

import com.finlyst.model.Transaction;
import com.finlyst.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionController {
    
    private final TransactionRepository transactionRepository;
    
    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    
    @PostMapping
    public ResponseEntity<Map<String, String>> addTransaction(@RequestBody Transaction transaction) {
        transactionRepository.save(transaction);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Transaction added successfully");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public List<Transaction> getUserTransactions(@PathVariable Long userId) {
        return transactionRepository.findByUserId(userId);
    }
    
    @GetMapping("/user/{userId}/type/{type}")
    public List<Transaction> getUserTransactionsByType(@PathVariable Long userId, @PathVariable String type) {
        return transactionRepository.findByUserIdAndType(userId, type);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteTransaction(@PathVariable Long id) {
        transactionRepository.delete(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Transaction deleted successfully");
        return ResponseEntity.ok(response);
    }
}