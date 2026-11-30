package com.example.paymentreconciliation.ingestion.parser;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.paymentreconciliation.source.SourceFormat;

@Component
public class ParserRegistry {

	private final List<TransactionParser> parsers;

	public ParserRegistry(List<TransactionParser> parsers) {
		this.parsers = List.copyOf(parsers);
	}

	public TransactionParser parserFor(SourceFormat format) {
		return parsers.stream()
			.filter(parser -> parser.supports(format))
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException("No parser for format " + format));
	}

}
