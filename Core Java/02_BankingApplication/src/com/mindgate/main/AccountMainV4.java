package com.mindgate.main;

import com.mindgate.main.domain.Current;

public class AccountMainV4 {
	public static void main(String[] args) {
		Current current = new Current(101, "Reema", 10000, 50000);

		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println("withdraw : 4000");
		current.withdraw(4000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println();

		System.out.println("withdraw : 9000");
		current.withdraw(9000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println();

		System.out.println("withdraw : 5000");
		current.withdraw(5000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println("-".repeat(80));

		System.out.println("deposit : 3000");
		current.deposit(3000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println();

		System.out.println("deposit : 10000");
		current.deposit(10000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());

		System.out.println();

		System.out.println("deposit : 3000");
		current.deposit(3000);
		System.out.println("Balance : " + current.getBalance());
		System.out.println("Overdraft Balance : " + current.getOverdraftBalance());
	}
}
