package com.example.paymentreconciliation.ingestion;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.paymentreconciliation.source.Source;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions", indexes = {
		@Index(name = "idx_txn_source_date", columnList = "source_id, txn_date"),
		@Index(name = "idx_txn_reference", columnList = "reference_id") })
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "source_id")
	private Source source;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "batch_id")
	private IngestionBatch batch;

	@Column(name = "reference_id", nullable = false)
	private String referenceId;

	private String bankReferenceId;

	@Column(nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;

	@Column(nullable = false, length = 3)
	private String currency;

	@Column(name = "txn_date", nullable = false)
	private LocalDate txnDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Direction direction;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TransactionStatus status;

	protected Transaction() {
	}

	public Transaction(Source source, IngestionBatch batch, String referenceId, String bankReferenceId,
			BigDecimal amount, String currency, LocalDate txnDate, Direction direction, TransactionStatus status) {
		this.source = source;
		this.batch = batch;
		this.referenceId = referenceId;
		this.bankReferenceId = bankReferenceId;
		this.amount = amount;
		this.currency = currency;
		this.txnDate = txnDate;
		this.direction = direction;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public Source getSource() {
		return source;
	}

	public IngestionBatch getBatch() {
		return batch;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public String getBankReferenceId() {
		return bankReferenceId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public String getCurrency() {
		return currency;
	}

	public LocalDate getTxnDate() {
		return txnDate;
	}

	public Direction getDirection() {
		return direction;
	}

	public TransactionStatus getStatus() {
		return status;
	}

}
