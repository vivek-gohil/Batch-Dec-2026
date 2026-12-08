package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.util.CalculationUtil;

public class Application {
	public static void display() {
		System.out.println("Welcome to Mindgate Mumbai");
	}
	
	public static void main(String[] args) {
		System.out.println("Hello World");
		//display();
		CalculationUtil calculationUtil = new CalculationUtil();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter First Number");
		double numberOne = scanner.nextDouble();
		System.out.println("Enter Second Number");
		double numberTwo = scanner.nextDouble();
		
		double result = calculationUtil.doAddition(numberOne, numberTwo);
		
		System.out.println("Addition of " + numberOne + " and " + numberTwo + " is " + (result));
		
		scanner.close();
	}
}
