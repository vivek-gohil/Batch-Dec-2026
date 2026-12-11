package com.mindgate.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.domain.SortEmployeeByName;
import com.mindgate.main.domain.SortEmployeeBySalary;

public class EmployeeMain {
	public static void main(String[] args) {
		Employee janmesh = new Employee(110, "Janmesh", 1000);
		Employee kshitij = new Employee(108, "Kshitij", 2000);
		Employee manasi = new Employee(111, "Manasi", 3000);
		Employee chetan = new Employee(107, "Chetan", 4000);
		Employee vijay = new Employee(105, "Vijay", 2500);
		Employee manjunath = new Employee(100, "Manjunath", 1500);

		// add all employees into list
		List<Employee> employeeList = new ArrayList<Employee>();
		employeeList.add(janmesh);
		employeeList.add(kshitij);
		employeeList.add(manasi);
		employeeList.add(chetan);
		employeeList.add(vijay);
		employeeList.add(manjunath);

		// Print all employees from List using for each
		for (Employee employee : employeeList) {
			System.out.println(employee);
		}

		// Sort all employees by employeeId
		Collections.sort(employeeList);

		// Print all employees from List using for each
		System.out.println();
		for (Employee employee : employeeList) {
			System.out.println(employee);
		}

		// Sort all employees by name - using comparator interface into new class
		SortEmployeeByName byName = new SortEmployeeByName();
		Collections.sort(employeeList, byName);

		// Print all employees from List using for each
		System.out.println();
		for (Employee employee : employeeList) {
			System.out.println(employee);
		}

		// Sort all employees by salary - using comparator interface into new class
		SortEmployeeBySalary bySalary = new SortEmployeeBySalary();
		Collections.sort(employeeList, bySalary);

		// Print all employees from List using for each
		System.out.println();
		for (Employee employee : employeeList) {
			System.out.println(employee);
		}
	}
}
