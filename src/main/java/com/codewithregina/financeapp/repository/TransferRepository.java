package com.codewithregina.financeapp.repository;

import com.codewithregina.financeapp.entity.TransferEntity;
import com.codewithregina.financeapp.entity.TransferType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface TransferRepository extends JpaRepository<TransferEntity, UUID> {

    // Find all transactions ordered by date (newest first)
    List<TransferEntity> findAllByOrderByDateDesc();

   List<TransferEntity> findByType(TransferType type);

    List<TransferEntity> findByDescriptionContainingIgnoreCase(String keyword);

    List<TransferEntity> findByDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    List<TransferEntity> findByAmountGreaterThanEqual(BigDecimal minAmount);
    List<TransferEntity> findByAmountLessThanEqual(BigDecimal maxAmount);

    @Query(value = "SELECT * FROM cardtransaction ORDER BY date DESC LIMIT 10", nativeQuery = true)
    List<TransferEntity> findRecentTransactions();

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM TransferEntity t WHERE t.type = 'INCOME'")
    BigDecimal getTotalIncome();

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM TransferEntity t WHERE t.type = 'EXPENSE'")
    BigDecimal getTotalExpenses();

    @Query("SELECT COALESCE(SUM(CASE WHEN t.type = 'INCOME' THEN t.amount ELSE -t.amount END), 0) FROM TransferEntity t")
    BigDecimal getBalance();

    
    @Query("SELECT t FROM TransferEntity t " +
           "WHERE (:description IS NULL OR LOWER(t.description) LIKE LOWER(CONCAT('%', :description, '%'))) " +
           "AND (:category IS NULL OR LOWER(t.merchant) LIKE LOWER(CONCAT('%', :category, '%'))) " +
           "AND (:type IS NULL OR t.type = :type) " +
           "AND (:minAmount IS NULL OR t.amount >= :minAmount) " +
           "AND (:maxAmount IS NULL OR t.amount <= :maxAmount)")
    List<TransferEntity> searchTransactions(String description, String category, String type,
                                            BigDecimal minAmount, BigDecimal maxAmount);
}
