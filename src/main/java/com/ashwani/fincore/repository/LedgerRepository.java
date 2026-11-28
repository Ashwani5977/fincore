package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerRepository extends JpaRepository<Ledger, Long> {

}
