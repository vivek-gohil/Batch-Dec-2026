package com.mindgate.main.domain;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculations {
	private int numberOne, numberTwo, result;

	public void accept() {
		System.out.println("accept() start");
		Scanner scanner = null;
		try {
			scanner = new Scanner(System.in);
			System.out.println("Enter first number");
			numberOne = scanner.nextInt();
			System.out.println("Enter second number");
			numberTwo = scanner.nextInt();
		} catch (InputMismatchException inputMismatchException) {
			System.out.println("Invalid Input");
		} finally {
			System.out.println("In finally block");
			if (scanner != null)
				scanner.close();
		}
		System.out.println("accept() end");
	}

	public void calculate() {
		System.out.println("calculate() start");
		result = numberOne / numberTwo;
		System.out.println("calculate() end");
	}

	public void display() {
		System.out.println("display() start");
		System.out.println("Result : " + result);
		System.out.println("display() end");
	}
}
