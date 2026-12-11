package com.mindgate.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionTest {
	public static void main(String[] args) {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String user = "training";
		String password = "training";
		String driver = "oracle.jdbc.OracleDriver";

		Connection connection = null;

		try {
			connection = DriverManager.getConnection(url, user, password);
			if (connection != null)
				System.out.println("Connection Successfull");
		} catch (SQLException e) {
			System.out.println("Connection Failed");
			System.out.println(e.getMessage());
		} finally {
			if (connection != null) {
				try {
					connection.close();
					connection = null;
				} catch (SQLException e) {
					System.out.println("Exception while closing Connection");
				}
			}
		}
	}
}
