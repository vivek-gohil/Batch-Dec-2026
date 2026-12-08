package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.domain.Account;
import com.mindgate.main.domain.Savings;

public class AccountMainV3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int accountNumber;
		String name,continueChoice;
		double balance;
		Account account;
		int choice;
		double amount;
		boolean result,isSalary;

		System.out.println("Enter account number");
		accountNumber = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter name");
		name = scanner.nextLine();
		System.out.println("Enter balance");
		balance = scanner.nextDouble();
		System.out.println("Do you want to open salary account true|false");
		isSalary = scanner.nextBoolean();

//		account = new Account();
//		account.setAccountNumber(accountNumber);
//		account.setName(name);
//		account.setBalance(balance);
//		account = new Account(accountNumber, name, balance);
		account = new Savings(accountNumber, name, balance, isSalary);
		
		
		System.out.println("Account Details");
		System.out.println("Account Number : " + account.getAccountNumber());
		System.out.println("Name : " + account.getName());
		System.out.println("Balance : " + account.getBalance());

		do {
			System.out.println("Menu");
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Check Balance");
			System.out.println("Enter your choice");
			choice = scanner.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter amount to withdraw");
				amount = scanner.nextDouble();
				result = account.withdraw(amount);
				if (result) {
					System.out.println("Withdraw successfull");
					System.out.println("Updated Balance : " + account.getBalance());
				} else {
					System.out.println("Withdraw failed");
					System.out.println("Balance : " + account.getBalance());
				}

				break;
			case 2:
				System.out.println("Enter amount to deposit");
				amount = scanner.nextDouble();
				result = account.deposit(amount);
				if (result) {
					System.out.println("Deposit successfull");
					System.out.println("Updated Balance : " + account.getBalance());
				} else {
					System.out.println("Deposit failed");
					System.out.println("Balance : " + account.getBalance());
				}
				break;
			case 3:
				System.out.println("Balance : " + account.getBalance());
				break;
			default:
				System.out.println("Invalid Choice");
				break;
			}
			System.out.println("Do you want to continue ? yes | no ");
			continueChoice = scanner.next();
		} while (continueChoice.equalsIgnoreCase("yes"));
		scanner.close();
	}
}
