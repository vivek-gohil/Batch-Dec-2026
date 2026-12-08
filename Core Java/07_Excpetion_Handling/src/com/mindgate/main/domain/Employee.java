package com.mindgate.main.domain;

import com.mindgate.main.exception.InvalidSalaryException;

public class Employee {
	private int employeeId;
	private String name;
	private double salary;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(int employeeId, String name, double salary) throws InvalidSalaryException {
		super();
		this.employeeId = employeeId;
		this.name = name;
		if (salary > 0)
			this.salary = salary;
		else
			throw new InvalidSalaryException("salary must be > 0");
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) throws InvalidSalaryException {
		if (salary > 0)
			this.salary = salary;
		else
			throw new InvalidSalaryException("salary must be > 0 ");
	}

}
