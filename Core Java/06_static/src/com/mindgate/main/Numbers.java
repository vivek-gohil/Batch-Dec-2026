package com.mindgate.main;

public class Numbers {
	private static int numberOne = 10;
	private int numberTwo = 10;

	public void display() {
		System.out.println("Static variable numberOne = " + numberOne);
		System.out.println("Non-Static variable numberTwo = " + numberTwo);
		numberOne = numberOne + 5;
		numberTwo = numberTwo + 5;
		System.out.println("Static variable numberOne = " + numberOne);
		System.out.println("Non-Static variable numberTwo = " + numberTwo);
	}

	public static void greet() {
		System.out.println("This is static method");
		System.out.println("Static method constains only static variables");
		System.out.println("Value of static variable : " + numberOne);
//		System.out.println("Value of non static variable : " + numberTwo);
	}
}
