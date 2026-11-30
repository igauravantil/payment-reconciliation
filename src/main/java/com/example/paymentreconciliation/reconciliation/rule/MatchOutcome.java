package com.example.paymentreconciliation.reconciliation.rule;

import java.math.BigDecimal;

import com.example.paymentreconciliation.reconciliation.ResultStatus;

public record MatchOutcome(ResultStatus status, BigDecimal amountDifference, String ruleName) {
}
