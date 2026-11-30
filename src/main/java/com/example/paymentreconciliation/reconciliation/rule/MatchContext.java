package com.example.paymentreconciliation.reconciliation.rule;

import java.util.List;

import com.example.paymentreconciliation.ingestion.Transaction;

public record MatchContext(String referenceId, List<Transaction> internal, List<Transaction> external) {

	public MatchContext {
		internal = List.copyOf(internal);
		external = List.copyOf(external);
	}

}
