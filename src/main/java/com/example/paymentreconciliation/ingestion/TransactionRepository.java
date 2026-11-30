package com.example.paymentreconciliation.ingestion;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	List<Transaction> findBySourceIdAndTxnDateBetween(Long sourceId, LocalDate from, LocalDate to);

}
