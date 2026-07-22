package com.iispl.model;

import java.math.BigDecimal;
import java.util.List;

public class CurrentAccount extends Account {
	private BigDecimal gstNumber;

	

	public CurrentAccount(String accountNumber, BigDecimal balance, boolean isActive, List<Transaction> transactionList,
			BigDecimal gstNumber) {
		super(accountNumber, balance, isActive, transactionList);
		this.gstNumber = gstNumber;
	}

	public BigDecimal getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(BigDecimal gstNumber) {
		this.gstNumber = gstNumber;
	}

}
