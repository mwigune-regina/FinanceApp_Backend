package com.codewithregina.financeapp.controller;

import com.codewithregina.financeapp.dtos.Transaction;
import com.codewithregina.financeapp.repository.TransactionRepository;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final List<Transaction> transactions = new ArrayList<>();

    public TransactionController() {
        transactions.add(new Transaction(1L, "Youtube", "Subscription", 15.0, "2024-06-01"));
        transactions.add(new Transaction(2L, "Stripe", "Salary", 3000.0, "2024-06-02"));
    }

    @GetMapping("/")
    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id){
        return transactions.stream()
                .filter(transaction -> transaction.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Transaction with ID " + id + " not found"));
    }

    @PostMapping("/")
    public Transaction addTransaction(@RequestBody Transaction tx) {
        tx.setId(transactions.size() + 1L); // assign a new id
        transactions.add(tx);
        return tx;
    }

    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable Long id, @RequestBody Transaction updated) {
        for (int i = 0; i < transactions.size(); i++) {
            if (transactions.get(i).getId().equals(id)) {
                updated.setId(id);
                transactions.set(i, updated);
                return updated;
            }
        }
        throw new RuntimeException("Transaction not found");
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Long id) {
        transactions.removeIf(transaction -> transaction.getId().equals(id));
    }
}
