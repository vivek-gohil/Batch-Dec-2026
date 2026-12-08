package com.mindgate.main;

import com.mindgate.main.domain.Account;

public class AccountMain {
	public static void main(String[] args) {
		Account account = new Account();
		account.setAccountNumber(101);
		account.setName("Reema");
		account.setBalance(10000);

		System.out.println("Account Number : " + account.getAccountNumber());
		System.out.println("Account Holder Name : " + account.getName());
		System.out.println("Balance : " + account.getBalance());
		
		System.out.println("---------------------------");
		
		
		
		
		
		
		
		Account account2 = new Account();
		account2.setAccountNumber(102);
		account2.setName("Seema");
		account2.setBalance(9000);
		
		System.out.println("Account Number : " + account2.getAccountNumber());
		System.out.println("Account Holder Name : " + account2.getName());
		System.out.println("Balance : " + account2.getBalance());
		
	}
}
