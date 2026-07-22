package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.TransactionType;

public class Transaction {
	private String transactionId;
	private TransactionType transactionType;
	private BigDecimal amount;
	private LocalDate transactionDate;

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public TransactionType getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}

	public LocalDate getLocalDate() {
		return transactionDate;
	}

	public void setLocalDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}
	

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Transaction(String transactionId, TransactionType transactionType, BigDecimal amount, LocalDate transactionDate) {
		super();
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionDate = transactionDate;
	}

	

}
