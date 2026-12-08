package com.mindgate.main;

public class NumbersMain {
	public static void main(String[] args) {
		Numbers numbers = new Numbers();
		numbers.display();

		System.out.println();

		Numbers numbers2 = new Numbers();
		numbers2.display();

		Numbers.greet();
	}
}
