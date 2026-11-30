package com.example.paymentreconciliation.source;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sources")
public class Source {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String code;

	@Column(nullable = false)
	private String name;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private SourceType type;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private SourceFormat format;

	@Column(nullable = false)
	private boolean active = true;

	protected Source() {
	}

	public Source(String code, String name, SourceType type, SourceFormat format) {
		this.code = code;
		this.name = name;
		this.type = type;
		this.format = format;
	}

	public Long getId() {
		return id;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public SourceType getType() {
		return type;
	}

	public SourceFormat getFormat() {
		return format;
	}

	public boolean isActive() {
		return active;
	}

}
