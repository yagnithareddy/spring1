package com.deloitte.jdbc.model;

public class Account {

	private long accountNo;
	private String customerName;
	private double balance;
	private String ifscCode;
	private String accountType;

	public Account() {

	}

	public Account(long accountNo, String customerName, double balance, String ifscCode, String accountType) {
		super();
		this.accountNo = accountNo;
		this.customerName = customerName;
		this.balance = balance;
		this.ifscCode = ifscCode;
		this.accountType = accountType;
	}
	
	

	public Account(String customerName, double balance, String ifscCode, String accountType) {
		super();
		this.customerName = customerName;
		this.balance = balance;
		this.ifscCode = ifscCode;
		this.accountType = accountType;
	}

	public long getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	@Override
	public String toString() {
		return "Account [accountNo=" + accountNo + ", customerName=" + customerName + ", balance=" + balance
				+ ", ifscCode=" + ifscCode + ", accountType=" + accountType + "]";
	}

}
