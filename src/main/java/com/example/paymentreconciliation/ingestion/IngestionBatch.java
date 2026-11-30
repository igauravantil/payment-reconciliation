package com.example.paymentreconciliation.ingestion;

import java.time.Instant;

import com.example.paymentreconciliation.source.Source;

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
@Table(name = "ingestion_batches")
public class IngestionBatch {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "source_id")
	private Source source;

	@Column(nullable = false)
	private String fileName;

	@Column(nullable = false)
	private String checksum;

	private int recordCount;

	private int errorCount;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private BatchStatus status;

	@Column(nullable = false)
	private Instant uploadedAt;

	protected IngestionBatch() {
	}

	public IngestionBatch(Source source, String fileName, String checksum, int recordCount, int errorCount,
			BatchStatus status) {
		this.source = source;
		this.fileName = fileName;
		this.checksum = checksum;
		this.recordCount = recordCount;
		this.errorCount = errorCount;
		this.status = status;
		this.uploadedAt = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public Source getSource() {
		return source;
	}

	public String getFileName() {
		return fileName;
	}

	public String getChecksum() {
		return checksum;
	}

	public int getRecordCount() {
		return recordCount;
	}

	public int getErrorCount() {
		return errorCount;
	}

	public BatchStatus getStatus() {
		return status;
	}

	public Instant getUploadedAt() {
		return uploadedAt;
	}

}
