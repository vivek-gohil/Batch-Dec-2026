package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.domain.Account;
import com.mindgate.main.domain.Current;
import com.mindgate.main.domain.Savings;

public class AccountMainV5 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int accountNumber, choice;
		String name, continueChoice;
		double balance, overdraftBalance, amount;
		boolean isSalary, result;
		Account account = null;

		System.out.println("Menu");
		System.out.println("1. Saving Account");
		System.out.println("2. Salary Account");
		System.out.println("3. Current Account");
		System.out.println("Enter your choice");
		choice = scanner.nextInt();
		if (choice > 0 && choice <= 3) {
			System.out.println("Enter account number");
			accountNumber = scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter name");
			name = scanner.nextLine();
			System.out.println("Enter balance");
			balance = scanner.nextDouble();

			switch (choice) {
			case 1:
				account = new Savings(accountNumber, name, balance, false);
				break;
			case 2:
				account = new Savings(accountNumber, name, balance, true);
				break;
			case 3:
				System.out.println("Enter overdraft balance");
				overdraftBalance = scanner.nextDouble();
				account = new Current(accountNumber, name, balance, overdraftBalance);
				break;
			}

			System.out.println("Account Details");
			System.out.println("Account number : " + account.getAccountNumber());
			System.out.println("Name : " + account.getName());
			System.out.println("Balance : " + account.getBalance());
			if (account instanceof Savings) {
				Savings savings = (Savings) account;
				if (savings.isSalary())
					System.out.println("Is Salary : " + savings.isSalary());
			}
			if (account instanceof Current) {
				Current current = (Current) account;
				System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
			}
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
						if (account instanceof Current) {
							Current current = (Current) account;
							System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
						}

					} else {
						System.out.println("Withdraw failed");
						System.out.println("Balance : " + account.getBalance());
						if (account instanceof Current) {
							Current current = (Current) account;
							System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
						}
					}

					break;
				case 2:
					System.out.println("Enter amount to deposit");
					amount = scanner.nextDouble();
					result = account.deposit(amount);
					if (result) {
						System.out.println("Deposit successfull");
						System.out.println("Updated Balance : " + account.getBalance());
						if (account instanceof Current) {
							Current current = (Current) account;
							System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
						}
					} else {
						System.out.println("Deposit failed");
						System.out.println("Balance : " + account.getBalance());
						if (account instanceof Current) {
							Current current = (Current) account;
							System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
						}
					}
					break;
				case 3:
					System.out.println("Balance : " + account.getBalance());
					if (account instanceof Current) {
						Current current = (Current) account;
						System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
					}
					break;
				default:
					System.out.println("Invalid Choice");
					break;
				}
				System.out.println("Do you want to continue ? yes | no ");
				continueChoice = scanner.next();
			} while (continueChoice.equalsIgnoreCase("yes"));
		} else {
			System.out.println("Invalid Choice");
		}

		scanner.close();
	}

}
