package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

}
