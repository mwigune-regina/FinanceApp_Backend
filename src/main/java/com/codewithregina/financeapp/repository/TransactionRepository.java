package com.codewithregina.financeapp.repository;

import com.codewithregina.financeapp.dtos.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // custom queries if any
}
