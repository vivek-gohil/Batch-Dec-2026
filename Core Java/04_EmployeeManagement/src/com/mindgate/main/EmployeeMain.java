package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.domain.Clerk;
import com.mindgate.main.domain.Employee;
import com.mindgate.main.domain.Manager;

public class EmployeeMain {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int employeeId, choice;
		String name;
		double basicSalary, incentives, bonus, hra, inHandSalary;
		Employee employee = null;
		System.out.println("Menu");
		System.out.println("1. Manager");
		System.out.println("2. Clerk");
		System.out.println("Please select role");
		choice = scanner.nextInt();
		if (choice > 0 && choice <= 2) {
			System.out.println("Enter employeeId");
			employeeId = scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter name");
			name = scanner.nextLine();
			System.out.println("Enter basic salary");
			basicSalary = scanner.nextDouble();
			switch (choice) {
			case 1:
				System.out.println("Enter incentives");
				incentives = scanner.nextDouble();
				employee = new Manager(employeeId, name, basicSalary, incentives);
				break;
			case 2:
				System.out.println("Enter bonus");
				bonus = scanner.nextDouble();
				employee = new Clerk(employeeId, name, basicSalary, bonus);
				break;
			}
			System.out.println("Selected Employee Details");
			System.out.println("Employee Id : " + employee.getEmployeeId());
			System.out.println("Name : " + employee.getName());
			System.out.println("Basic Salary : " + employee.getBasicSalary());
			if (employee instanceof Manager) {
				Manager manager = (Manager) employee;
				System.out.println("Incentives : " + manager.getIncentives());
			}
			if (employee instanceof Clerk) {
				Clerk clerk = (Clerk) employee;
				System.out.println("Bonus : " + clerk.getBonus());
			}
			System.out.println("Enter HRA to calculate in-hand salary");
			hra = scanner.nextDouble();
			inHandSalary = employee.calculateInHandSalary(hra);
			System.out.println("In-hand salary : " + inHandSalary);
		} else {
			System.out.println("Invalid Choice");
		}

	}
}
