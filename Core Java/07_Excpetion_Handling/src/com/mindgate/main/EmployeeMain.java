package com.mindgate.main;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.exception.InvalidSalaryException;

public class EmployeeMain {
	public static void main(String[] args) {

		try {
			Employee employee = new Employee(101, "Test", 0);
			System.out.println(employee.getEmployeeId());
			System.out.println(employee.getName());
			System.out.println(employee.getSalary());
		} catch (InvalidSalaryException e) {
			System.out.println(e.getMessage());
		}
	}

}
