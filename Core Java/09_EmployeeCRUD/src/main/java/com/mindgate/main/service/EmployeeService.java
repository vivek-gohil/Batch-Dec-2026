package com.mindgate.main.service;

import java.util.List;

import com.mindgate.main.domain.Employee;
import com.mindgate.main.repository.EmployeeRepository;

public class EmployeeService implements EmployeeServiceInterface {

	private EmployeeRepository employeeRepository = new EmployeeRepository();

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.getAllEmployees();
	}

	@Override
	public boolean addNewEmployee(Employee employee) {
		return employeeRepository.addNewEmployee(employee);
	}

	@Override
	public boolean deleteEmployeeByEmployeeId(int employeeId) {
		return employeeRepository.deleteEmployeeByEmployeeId(employeeId);
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		return employeeRepository.updateEmployee(employee);
	}

	@Override
	public Employee getEmployeeByEmployeeId(int employeeId) {
		return employeeRepository.getEmployeeByEmployeeId(employeeId);
	}

}
