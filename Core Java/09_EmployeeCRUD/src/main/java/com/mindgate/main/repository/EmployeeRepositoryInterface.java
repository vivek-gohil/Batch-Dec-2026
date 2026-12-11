package com.mindgate.main.repository;

import java.util.List;

import com.mindgate.main.domain.Employee;

public interface EmployeeRepositoryInterface {
	List<Employee> getAllEmployees();

	boolean addNewEmployee(Employee employee);

	boolean deleteEmployeeByEmployeeId(int employeeId);

	Employee updateEmployee(Employee employee);
	
	Employee getEmployeeByEmployeeId(int employeeId);
}
