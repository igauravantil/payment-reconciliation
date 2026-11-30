package com.example.paymentreconciliation.reconciliation;

import java.time.LocalDate;

public interface ReconciliationEngine {

	ReconciliationRun run(Long internalSourceId, Long externalSourceId, LocalDate from, LocalDate to);

}
