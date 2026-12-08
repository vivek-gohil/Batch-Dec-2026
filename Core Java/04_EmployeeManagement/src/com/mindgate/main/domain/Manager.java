package com.mindgate.main.domain;

public class Manager extends Employee {
	private double incentives;

	public Manager() {
		// TODO Auto-generated constructor stub
	}

	public Manager(int employeeId, String name, double basicSalary, double incentives) {
		super(employeeId, name, basicSalary);
		this.incentives = incentives;
	}

	@Override
	public double calculateInHandSalary(double hra) {
		return hra + getBasicSalary() + incentives;
	}

	public double getIncentives() {
		return incentives;
	}

	public void setIncentives(double incentives) {
		this.incentives = incentives;
	}

}
