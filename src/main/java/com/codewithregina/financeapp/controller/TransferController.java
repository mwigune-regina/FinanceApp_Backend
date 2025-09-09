package com.codewithregina.financeapp.controller;

import com.codewithregina.financeapp.entity.TransferEntity;
import com.codewithregina.financeapp.repository.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

@RestController
@RequestMapping("/api/cardtransaction")
@CrossOrigin(origins = "*") 
public class TransferController {

    @Autowired
    private TransferRepository repository;

     @GetMapping
    public ResponseEntity<?> getTransactions(@RequestParam(defaultValue = "0") int limit) {
        try {
            if (limit > 0) {
                Pageable pageable = PageRequest.of(0, limit);
                return ResponseEntity.ok(repository.findAll(pageable).getContent());
            }
            return ResponseEntity.ok(repository.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error retrieving transactions: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTransaction(@PathVariable UUID id) {
        try {
            Optional<TransferEntity> transaction = repository.findById(id);

            if (transaction.isPresent()) {
                return ResponseEntity.ok(transaction.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                     .body("Transaction with ID " + id + " not found");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error retrieving transaction: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createTransaction(@RequestBody TransferEntity transaction) {
        try{
            return ResponseEntity.ok().body(repository.save(transaction));
         } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error posting transaction: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public TransferEntity updateTransaction(@PathVariable UUID id, @RequestBody TransferEntity updated) {
        return repository.findById(id).map(t -> {
            t.setMerchant(updated.getMerchant());
            t.setAmount(updated.getAmount());
            t.setDescription(updated.getDescription());
            t.setType(updated.getType());
            // t.setDate(updated.getDate());
            return repository.save(t);
        }).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable UUID id) {
        repository.deleteById(id);
    }
}
