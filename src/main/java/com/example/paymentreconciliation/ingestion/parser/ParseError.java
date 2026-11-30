package com.example.paymentreconciliation.ingestion.parser;

public record ParseError(int rowNumber, String reason) {
}
