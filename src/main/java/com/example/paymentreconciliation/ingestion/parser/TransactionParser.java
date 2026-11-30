package com.example.paymentreconciliation.ingestion.parser;

import java.io.InputStream;

import com.example.paymentreconciliation.source.SourceFormat;

public interface TransactionParser {

	boolean supports(SourceFormat format);

	ParseResult parse(InputStream input);

}
