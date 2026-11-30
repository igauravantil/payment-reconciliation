package com.example.paymentreconciliation.reconciliation;

public enum ResultStatus {
	MATCHED,
	AMOUNT_MISMATCH,
	STATUS_MISMATCH,
	MISSING_IN_EXTERNAL,
	MISSING_IN_INTERNAL,
	DUPLICATE,
	PENDING
}
