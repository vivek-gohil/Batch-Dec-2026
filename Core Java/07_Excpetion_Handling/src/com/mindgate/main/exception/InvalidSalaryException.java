package com.mindgate.main.exception;
// Throwable - Exception(Checked) - RuntimeException(Unchecked)

// If class extends Exception - checked Exception
// If class extends RuntimeException - unchecked Exception 

// What is checked Exception ?
// Statement may throw or get exception
// Its compulsory to handle or throw the exception

// What is unchecked Exception ?
// Statement may throw or get exception
// But its not compulsory to to handle or throw the exception

public class InvalidSalaryException extends Exception {
	public InvalidSalaryException(String message) {
		super(message);
	}
}
