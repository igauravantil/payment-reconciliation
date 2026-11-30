package com.example.paymentreconciliation.ingestion.parser;

import java.util.List;

public record ParseResult(List<ParsedRecord> records, List<ParseError> errors) {

	public ParseResult {
		records = List.copyOf(records);
		errors = List.copyOf(errors);
	}

	public boolean hasErrors() {
		return !errors.isEmpty();
	}

}
