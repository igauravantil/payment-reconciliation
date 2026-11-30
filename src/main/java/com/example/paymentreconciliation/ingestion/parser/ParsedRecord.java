package com.example.paymentreconciliation.ingestion.parser;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.paymentreconciliation.ingestion.Direction;
import com.example.paymentreconciliation.ingestion.TransactionStatus;

public record ParsedRecord(String referenceId, String bankReferenceId, BigDecimal amount, String currency,
		LocalDate txnDate, Direction direction, TransactionStatus status) {
}
