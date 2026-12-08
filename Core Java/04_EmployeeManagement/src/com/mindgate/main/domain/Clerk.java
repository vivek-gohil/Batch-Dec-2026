package com.mindgate.main.domain;

public class Clerk extends Employee {
	private double bonus;

	public Clerk() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateInHandSalary(double hra) {
		return hra + getBasicSalary() + bonus;
	}

	public Clerk(int employeeId, String name, double basicSalary, double bonus) {
		super(employeeId, name, basicSalary);
		this.bonus = bonus;
	}

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

}
