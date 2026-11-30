package com.example.paymentreconciliation.reconciliation;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReconciliationResultRepository extends JpaRepository<ReconciliationResult, Long> {

	List<ReconciliationResult> findByRunId(Long runId);

	List<ReconciliationResult> findByRunIdAndStatus(Long runId, ResultStatus status);

}
