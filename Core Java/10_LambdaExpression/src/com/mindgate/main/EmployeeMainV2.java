package com.mindgate.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.mindgate.main.domain.Employee;

public class EmployeeMainV2 {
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

		System.out.println();
		// Sort All Employees by name - using lambda Expression
		Collections.sort(employeeList, (e1, e2) -> e1.getName().compareTo(e2.getName()));
		// Print all Employees
		employeeList.forEach(e -> System.out.println(e));

		System.out.println();

		// Sort All Employees by salary - using lambda Expression
		Collections.sort(employeeList, (e1, e2) -> (int) (e1.getSalary() - e2.getSalary()));
		// Print all Employees
		employeeList.forEach(e -> System.out.println(e));
	}
}
