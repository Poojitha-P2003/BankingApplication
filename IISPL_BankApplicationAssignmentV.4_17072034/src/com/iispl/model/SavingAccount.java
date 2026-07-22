package com.iispl.model;

import java.math.BigDecimal;
import java.util.List;

public class SavingAccount extends Account {
	private BigDecimal rateOfInterest;

	public SavingAccount(String accountNumber, BigDecimal balance, boolean isActive, List<Transaction> transactionList,
			BigDecimal rateOfInterest) {
		super(accountNumber, balance, isActive, transactionList);
		this.rateOfInterest = rateOfInterest;
	}

	public BigDecimal getRateOfInterest() {
		return rateOfInterest;
	}

	public void setRateOfInterest(BigDecimal rateOfInterest) {
		this.rateOfInterest = rateOfInterest;
	}

}
