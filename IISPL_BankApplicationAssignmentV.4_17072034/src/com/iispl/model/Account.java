package com.iispl.model;

import java.math.BigDecimal;
import java.util.List;

public abstract class Account {
	 private String accountNumber;
	    private BigDecimal balance;
	    private boolean isActive;
	    private List<Transaction> transactionList;
		
		public String getAccountNumber() {
			return accountNumber;
		}

		public void setAccountNumber(String accountNumber) {
			this.accountNumber = accountNumber;
		}

		public BigDecimal getBalance() {
			return balance;
		}

		public void setBalance(BigDecimal balance) {
			this.balance = balance;
		}

		public boolean isActive() {
			return isActive;
		}

		public void setActive(boolean isActive) {
			this.isActive = isActive;
		}

		public List<Transaction> getTransactionList() {
			return transactionList;
		}

		public void setTransactionList(List<Transaction> transactionList) {
			this.transactionList = transactionList;
		}

		public Account(String accountNumber, BigDecimal balance, boolean isActive, List<Transaction> transactionList) {
			super();
			this.accountNumber = accountNumber;
			this.balance = balance;
			this.isActive = isActive;
			this.transactionList = transactionList;
		}

		
		
		
		
		
	    
	    

}
