package com.example.paymentreconciliation.reconciliation;

import java.time.Instant;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

import com.example.paymentreconciliation.source.Source;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapKeyEnumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "reconciliation_runs")
public class ReconciliationRun {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "internal_source_id")
	private Source internalSource;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "external_source_id")
	private Source externalSource;

	@Column(nullable = false)
	private LocalDate periodFrom;

	@Column(nullable = false)
	private LocalDate periodTo;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RunStatus status;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "reconciliation_run_counts", joinColumns = @JoinColumn(name = "run_id"))
	@MapKeyEnumerated(EnumType.STRING)
	@MapKeyColumn(name = "result_status")
	@Column(name = "result_count")
	private Map<ResultStatus, Long> counts = new EnumMap<>(ResultStatus.class);

	@Column(nullable = false)
	private Instant startedAt;

	private Instant completedAt;

	protected ReconciliationRun() {
	}

	public ReconciliationRun(Source internalSource, Source externalSource, LocalDate periodFrom, LocalDate periodTo) {
		this.internalSource = internalSource;
		this.externalSource = externalSource;
		this.periodFrom = periodFrom;
		this.periodTo = periodTo;
		this.status = RunStatus.RUNNING;
		this.startedAt = Instant.now();
	}

	public void complete(Map<ResultStatus, Long> counts) {
		this.counts.clear();
		this.counts.putAll(counts);
		finish(RunStatus.COMPLETED);
	}

	public void fail() {
		finish(RunStatus.FAILED);
	}

	private void finish(RunStatus finalStatus) {
		this.status = finalStatus;
		this.completedAt = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public Source getInternalSource() {
		return internalSource;
	}

	public Source getExternalSource() {
		return externalSource;
	}

	public LocalDate getPeriodFrom() {
		return periodFrom;
	}

	public LocalDate getPeriodTo() {
		return periodTo;
	}

	public RunStatus getStatus() {
		return status;
	}

	public Map<ResultStatus, Long> getCounts() {
		return Map.copyOf(counts);
	}

	public Instant getStartedAt() {
		return startedAt;
	}

	public Instant getCompletedAt() {
		return completedAt;
	}

}
