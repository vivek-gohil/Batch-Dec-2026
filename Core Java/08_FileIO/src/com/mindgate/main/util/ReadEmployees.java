package com.mindgate.main.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.StringTokenizer;

import com.mindgate.main.domain.Employee;

public class ReadEmployees {
	private Reader reader;

	public ReadEmployees(File file) {
		try {
			reader = new FileReader(file);
		} catch (FileNotFoundException e) {
			System.out.println("Invalid File Path");
			System.out.println(e.getMessage());
		}
	}

	public void printFileContent() {
		if (reader != null) {
			try {
				String singleEmployee = "";
				int c = reader.read();
				while (c != -1) {
					char cr = (char) c;
					if (cr == '|') {
						System.out.println();
						String[] data = singleEmployee.split(",");
						int employeeId = Integer.parseInt(data[0]);
						String name = data[1];
						double salary = Double.parseDouble(data[2]);

						Employee employee = new Employee(employeeId, name, salary);
						System.out.println("EmployeeId = " + employee.getEmployeeId());
						System.out.println("Name = " + employee.getName());
						System.out.println("Salary = " + employee.getSalary());
						singleEmployee = "";
					} else {
						singleEmployee = singleEmployee + cr;
					}

					c = reader.read();

				}
			} catch (IOException e) {
				System.out.println("Exception while reading file");
			} finally {
				try {
					reader.close();
					reader = null;
				} catch (IOException e) {
					System.out.println("Exception while closing reader");
				}
			}
		}
	}

}
