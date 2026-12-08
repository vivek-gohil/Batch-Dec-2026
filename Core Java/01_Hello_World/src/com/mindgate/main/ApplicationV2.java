package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.util.SquareUtil;

public class ApplicationV2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		SquareUtil squareUtil = new SquareUtil();

		System.out.println("Enter number to print square");
		double number = scanner.nextDouble();

		double result = squareUtil.getSquareOfNumber(number);

		System.out.println("Squre of " + number + " is " + result);
		
		scanner.close();

	}
}
