package com.mindgate.main;

import java.io.File;

import com.mindgate.main.util.ReadEmployees;
import com.mindgate.main.util.ReadFileUtil;

public class EmployeeFileIO {
	public static void main(String[] args) {
		String path = "c:/fileio/employees.txt";
		File file = new File(path);
		ReadEmployees readEmployees = new ReadEmployees(file);
		readEmployees.printFileContent();
	}
}
