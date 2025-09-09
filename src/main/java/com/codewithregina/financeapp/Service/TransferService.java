package com.codewithregina.financeapp.service;

import com.codewithregina.financeapp.entity.TransferEntity;
import com.codewithregina.financeapp.entity.TransferType;
import com.codewithregina.financeapp.mapper.TransferMapper;
import com.codewithregina.financeapp.dtos.TransferResponseDTO;
import com.codewithregina.financeapp.repository.TransferRepository;
import com.codewithregina.financeapp.service.TransferService.FinancialSummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class TransferService {

    @Autowired
    private TransferRepository transferRepository;

    // Create a new transaction
    public TransferEntity createTransaction(TransferEntity transaction) {
        if (transaction.getDate() == null) {
            transaction.setDate(LocalDateTime.now());
        }
        return transferRepository.save(transaction);
    }

    // Get all transactions
    public List<TransferEntity> getAllTransactions() {
        return transferRepository.findAllByOrderByDateDesc();
    }

    // Get transaction by ID
    public Optional<TransferEntity> getTransactionById(UUID id) {
        return transferRepository.findById(id);
    }

    // Update transaction
    public TransferEntity updateTransaction(UUID id, TransferEntity updatedTransaction) {
        return transferRepository.findById(id)
                .map(transaction -> {
                    transaction.setDescription(updatedTransaction.getDescription());
                    transaction.setAmount(updatedTransaction.getAmount());
                    transaction.setType(updatedTransaction.getType());
                    transaction.setDate(updatedTransaction.getDate());
                    return transferRepository.save(transaction);
                })
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    // Delete a transaction
    public void deleteTransaction(UUID id) {
        if (!transferRepository.existsById(id)) {
            throw new RuntimeException("Transaction not found with id: " + id);
        }
        transferRepository.deleteById(id);
    }

    public List<TransferResponseDTO> getTransactionsByType(String typeStr) {
    TransferType type = TransferType.valueOf(typeStr.toUpperCase());
    return transferRepository.findByType(type)
            .stream()
            .map(TransferMapper::toDto)
            .toList();
}

    // Get transactions by date range
    public List<TransferResponseDTO> getTransactionsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return transferRepository.findByDateBetween(startDate, endDate)
                .stream()
                .map(TransferMapper::toDto)
                .toList();
    }

    // Search by description
    public List<TransferResponseDTO> searchTransactionsByDescription(String keyword) {
        return transferRepository.findByDescriptionContainingIgnoreCase(keyword)
                .stream()
                .map(TransferMapper::toDto)
                .toList();
    }

    // Get transactions by amount range
    public List<TransferResponseDTO> getTransactionsByAmountRange(Float min, Float max) {
        BigDecimal minAmount = min != null ? BigDecimal.valueOf(min) : null;
        BigDecimal maxAmount = max != null ? BigDecimal.valueOf(max) : null;

        List<TransferEntity> filtered;

        if (minAmount != null && maxAmount != null) {
            filtered = transferRepository.findByAmountGreaterThanEqual(minAmount)
                    .stream()
                    .filter(t -> t.getAmount().compareTo(maxAmount) <= 0)
                    .toList();
        } else if (minAmount != null) {
            filtered = transferRepository.findByAmountGreaterThanEqual(minAmount);
        } else if (maxAmount != null) {
            filtered = transferRepository.findByAmountLessThanEqual(maxAmount);
        } else {
            filtered = getAllTransactions();
        }

        return filtered.stream().map(TransferMapper::toDto).toList();
    }

    // Financial summary
    public FinancialSummary getFinancialSummary() {
        BigDecimal totalIncome = transferRepository.getTotalIncome();
        BigDecimal totalExpenses = transferRepository.getTotalExpenses();
        BigDecimal balance = transferRepository.getBalance();

        return new FinancialSummary(totalIncome, totalExpenses, balance);
    }

    // Inner class for summary
    public static class FinancialSummary {
        private final BigDecimal totalIncome;
        private final BigDecimal totalExpenses;
        private final BigDecimal balance;

        public FinancialSummary(BigDecimal totalIncome, BigDecimal totalExpenses, BigDecimal balance) {
            this.totalIncome = totalIncome != null ? totalIncome : BigDecimal.ZERO;
            this.totalExpenses = totalExpenses != null ? totalExpenses : BigDecimal.ZERO;
            this.balance = balance != null ? balance : BigDecimal.ZERO;
        }

        public BigDecimal getTotalIncome() { return totalIncome; }
        public BigDecimal getTotalExpenses() { return totalExpenses; }
        public BigDecimal getBalance() { return balance; }
    }
}
