package com.example.paymentreconciliation.reconciliation;

import java.math.BigDecimal;

import com.example.paymentreconciliation.ingestion.Transaction;
import com.example.paymentreconciliation.ingestion.TransactionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reconciliation_results")
public class ReconciliationResult {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "run_id")
	private ReconciliationRun run;

	@Column(nullable = false)
	private String referenceId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "internal_txn_id")
	private Transaction internalTxn;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "external_txn_id")
	private Transaction externalTxn;

	@Enumerated(EnumType.STRING)
	private TransactionStatus internalStatus;

	@Enumerated(EnumType.STRING)
	private TransactionStatus externalStatus;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ResultStatus status;

	@Column(precision = 19, scale = 4)
	private BigDecimal amountDifference;

	@Column(nullable = false)
	private String ruleApplied;

	protected ReconciliationResult() {
	}

	public ReconciliationResult(ReconciliationRun run, String referenceId, Transaction internalTxn,
			Transaction externalTxn, ResultStatus status, BigDecimal amountDifference, String ruleApplied) {
		this.run = run;
		this.referenceId = referenceId;
		this.internalTxn = internalTxn;
		this.externalTxn = externalTxn;
		this.internalStatus = statusOf(internalTxn);
		this.externalStatus = statusOf(externalTxn);
		this.status = status;
		this.amountDifference = amountDifference;
		this.ruleApplied = ruleApplied;
	}

	private static TransactionStatus statusOf(Transaction txn) {
		return txn == null ? null : txn.getStatus();
	}

	public Long getId() {
		return id;
	}

	public ReconciliationRun getRun() {
		return run;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public Transaction getInternalTxn() {
		return internalTxn;
	}

	public Transaction getExternalTxn() {
		return externalTxn;
	}

	public TransactionStatus getInternalStatus() {
		return internalStatus;
	}

	public TransactionStatus getExternalStatus() {
		return externalStatus;
	}

	public ResultStatus getStatus() {
		return status;
	}

	public BigDecimal getAmountDifference() {
		return amountDifference;
	}

	public String getRuleApplied() {
		return ruleApplied;
	}

}
