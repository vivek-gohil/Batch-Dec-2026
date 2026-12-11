package com.mindgate.main;

import com.mindgate.main.domain.Calculations;

public class CalculationsMain {
	public static void main(String[] args) {
		Calculations multiplication = (n1, n2) -> n1 * n2;
		Calculations divistion = (n1, n2) -> n1 / n2;
		Calculations subtraction = (n1, n2) -> n1 - n2;

		double result = multiplication.doCalcuations(10, 20);
		System.out.println("Result " + result);

		System.out.println();

		result = subtraction.doCalcuations(10, 20);
		System.out.println("Result " + result);

		System.out.println();

		result = divistion.doCalcuations(10, 20);
		System.out.println("Result " + result);

	}
}
