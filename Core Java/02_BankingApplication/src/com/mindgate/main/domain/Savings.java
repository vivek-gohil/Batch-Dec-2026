package com.mindgate.main.domain;

public class Savings extends Account {
	private double minimumBalance = 1500;
	private boolean isSalary;

	public Savings() {
		System.out.println("Savings class object created");
		System.out.println("Default constructor of Savings");
	}

	public Savings(int accountNumber, String name, double balance, boolean isSalary) {
		super(accountNumber, name, balance);
		this.isSalary = isSalary;
		System.out.println("Savings class object created");
		System.out.println("Overloaded constructor of Savings");
	}

	@Override
	public boolean withdraw(double amount) {
		if (amount > 0 && isSalary) {
			setBalance(getBalance() - amount);
			return true;
		} else {
			if (getBalance() - amount >= minimumBalance) {
				setBalance(getBalance() - amount);
				return true;
			}
			return false;
		}
	}

	@Override
	public boolean deposit(double amount) {
		if (amount > 0) {
			setBalance(getBalance() + amount);
			return true;
		} else {
			return false; 
		}
	}

	public boolean isSalary() {
		return isSalary;
	}

	public void setSalary(boolean isSalary) {
		this.isSalary = isSalary;
	}

}
