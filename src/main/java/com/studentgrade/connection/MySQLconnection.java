package com.studentgrade.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLconnection {

	

	private static final String database_url = "jdbc:mysql://localhost:3306/hani_db?serverTimezone=UTC";
	private static final String driver = "com.mysql.cj.jdbc.Driver";
	private static final String database_user = "root";
	private static final String database_password = "Hanimyhoney29?03";

	public Connection getCnn() throws SQLException {
		Connection connection = null;
		try {
			Class.forName(driver);
			System.out.print("driver load is success");
			connection = DriverManager.getConnection(database_url, database_user, database_password);
			System.out.print("database connected ");

		} catch (ClassNotFoundException e) {
			throw new SQLException("Mysql jdbc driver not found: " + e.getMessage());

		}
		return connection;
	}

}
