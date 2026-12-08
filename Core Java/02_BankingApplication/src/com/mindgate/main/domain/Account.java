package com.mindgate.main.domain;

public abstract class Account {
	private int accountNumber;
	private String name;
	private double balance;

	public Account() {
		System.out.println("Account class object created");
		System.out.println("Default constructor of Account");
	}

	public Account(int accountNumber, String name, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.name = name;
		this.balance = balance;
		System.out.println("Account class object created");
		System.out.println("Overloaded constructor of Account");
	}

	public abstract boolean withdraw(double amount);

	public abstract boolean deposit(double amount) ;

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

}
