package com.mindgate.main.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mindgate.main.domain.Employee;

public class EmployeeRepository implements EmployeeRepositoryInterface {

	private String user = "training";
	private String password = "training";
	private String url = "jdbc:oracle:thin:@localhost:1521:xe";

	private Connection connection;
	private PreparedStatement preparedStatement;
	private ResultSet resultSet;

	private static final String SELECT_ALL_EMPLOYEES = "SELECT * FROM employee_details";
	private static final String INSERT_NEW_EMPLOYEE = "INSERT INTO employee_details VALUES(employee_id_sq.nextVal,?,?)";
	private static final String SELECT_EMPLOYEE_BY_EMPLOYEE_ID = "SELECT * FROM employee_details WHERE employee_id = ?";
	private static final String DELETE_EMPLOYEE_BY_EMPLOYEE_ID = "DELETE FROM employee_details WHERE employee_id = ?";
	private static final String UPDATE_EMPLOYEE = "UPDATE employee_details SET name = ? , salary = ? WHERE employee_id = ?";

	@Override
	public List<Employee> getAllEmployees() {
		try {
			connection = DriverManager.getConnection(url, user, password);
			preparedStatement = connection.prepareStatement(SELECT_ALL_EMPLOYEES);
			resultSet = preparedStatement.executeQuery();
			List<Employee> employeeList = new ArrayList<Employee>();

			while (resultSet.next()) {
				int employeeId = resultSet.getInt("employee_id");
				String name = resultSet.getString("name");
				double salary = resultSet.getDouble("salary");

				Employee employee = new Employee(employeeId, name, salary);

				employeeList.add(employee);
			}
			return employeeList;

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					resultSet.close();
					resultSet = null;
					preparedStatement.close();
					preparedStatement = null;
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
		return null;
	}

	@Override
	public boolean addNewEmployee(Employee employee) {
		try {
			connection = DriverManager.getConnection(url, user, password);
			preparedStatement = connection.prepareStatement(INSERT_NEW_EMPLOYEE);
			preparedStatement.setString(1, employee.getName());
			preparedStatement.setDouble(2, employee.getSalary());
			int rowCount = preparedStatement.executeUpdate();
			if (rowCount > 0)
				return true;
			else
				return false;

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					preparedStatement.close();
					preparedStatement = null;
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
		return false;
	}

	@Override
	public boolean deleteEmployeeByEmployeeId(int employeeId) {
		try {
			connection = DriverManager.getConnection(url, user, password);
			preparedStatement = connection.prepareStatement(DELETE_EMPLOYEE_BY_EMPLOYEE_ID);
			preparedStatement.setInt(1, employeeId);
			int rowCount = preparedStatement.executeUpdate();
			if (rowCount > 0)
				return true;
			else
				return false;

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					preparedStatement.close();
					preparedStatement = null;
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
		return false;
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		try {
			connection = DriverManager.getConnection(url, user, password);
			preparedStatement = connection.prepareStatement(UPDATE_EMPLOYEE);
			preparedStatement.setString(1, employee.getName());
			preparedStatement.setDouble(2, employee.getSalary());
			preparedStatement.setInt(3, employee.getEmployeeId());
			int rowCount = preparedStatement.executeUpdate();
			if (rowCount > 0)
				return employee;
			else
				return null;

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					preparedStatement.close();
					preparedStatement = null;
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
		return null;
	}

	@Override
	public Employee getEmployeeByEmployeeId(int employeeId) {
		try {
			connection = DriverManager.getConnection(url, user, password);
			preparedStatement = connection.prepareStatement(SELECT_EMPLOYEE_BY_EMPLOYEE_ID);
			preparedStatement.setInt(1, employeeId);
			resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				employeeId = resultSet.getInt("employee_id");
				String name = resultSet.getString("name");
				double salary = resultSet.getDouble("salary");

				Employee employee = new Employee(employeeId, name, salary);

				return employee;
			}

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					resultSet.close();
					resultSet = null;
					preparedStatement.close();
					preparedStatement = null;
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
		return null;
	}

}
