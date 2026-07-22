package com.iispl.model;

import java.util.List;

public class Customer {
	private String customerCode;
	private String customerName;
	private List<Account> accountList;
	public Customer(String customerCode, String customerName, List<Account> accountList) {
		super();
		this.customerCode = customerCode;
		this.customerName = customerName;
		this.accountList = accountList;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<Account> getAccountList() {
		return accountList;
	}
	public void setAccountList(List<Account> accountList) {
		this.accountList = accountList;
	}
	
	
	
	

}
