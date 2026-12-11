package com.mindgate.main;

import java.util.List;
import java.util.Scanner;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.service.EmployeeService;

public class EmployeeCRUDMain {

	public static void main(String[] args) {
		EmployeeService employeeService = new EmployeeService();
		Scanner scanner = new Scanner(System.in);
		Employee employee = null;
		boolean result = false;
		List<Employee> employeeList = null;
		int choice;
		String continueChoice;
		int employeeId;
		String name;
		double salary;

		do {
			System.out.println("Menu");
			System.out.println("1. Add New Employee");
			System.out.println("2. Update Employee");
			System.out.println("3. Delete Employee");
			System.out.println("4. Get Single Employee");
			System.out.println("5. Get All Employees");
			System.out.println("Enter your choice");
			choice = scanner.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter name");
				name = scanner.next();
				System.out.println("Enter salary");
				salary = scanner.nextDouble();

				employee = new Employee(0, name, salary);

				result = employeeService.addNewEmployee(employee);

				if (result)
					System.out.println("Employee added successfully");
				else
					System.out.println("Failed to new employee!");
				break;
			case 2:
				System.out.println("Ener EmployeeId");
				employeeId = scanner.nextInt();
				System.out.println("Enter name");
				name = scanner.next();
				System.out.println("Enter salary");
				salary = scanner.nextDouble();

				employee = new Employee(employeeId, name, salary);

				employee = employeeService.updateEmployee(employee);

				if (employee != null)
					System.out.println("Employee updated successfully");
				else
					System.out.println("Failed to update employee!");
				break;
			case 3:
				System.out.println("Enter employeeId");
				employeeId = scanner.nextInt();
				result = employeeService.deleteEmployeeByEmployeeId(employeeId);
				if (result)
					System.out.println("Employee deleted successfully");
				else
					System.out.println("Invalid employeeId");
				break;
			case 4:
				System.out.println("Enter employeeId");
				employeeId = scanner.nextInt();
				employee = employeeService.getEmployeeByEmployeeId(employeeId);
				if (employee != null)
					System.out.println(employee);
				else
					System.out.println("Invalid employeeId");
				break;
			case 5:
				employeeList = employeeService.getAllEmployees();
				if (employeeList.size() > 0) {
					for (Employee e : employeeList) {
						System.out.println(e);
					}
				} else {
					System.out.println("No data found!!");
				}
				break;

			default:
				System.out.println("Invalid Choice");
				break;
			}
			System.out.println("Do you want to continue");
			continueChoice = scanner.next();
		} while (continueChoice.equalsIgnoreCase("yes"));

	}

}
