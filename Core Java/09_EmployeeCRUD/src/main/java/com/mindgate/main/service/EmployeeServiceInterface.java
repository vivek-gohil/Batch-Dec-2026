package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.domain.Employee;

public interface EmployeeServiceInterface {
	List<Employee> getAllEmployees();

	boolean addNewEmployee(Employee employee);

	boolean deleteEmployeeByEmployeeId(int employeeId);

	Employee updateEmployee(Employee employee);

	Employee getEmployeeByEmployeeId(int employeeId);
}
