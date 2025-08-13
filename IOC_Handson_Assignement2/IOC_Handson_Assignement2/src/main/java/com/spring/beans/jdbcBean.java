package com.spring.beans;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcBean {

	private String driverName;
	private String url;
	private String username;
	private String password;

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String createConnection() {
		Connection con = null;
		try {
			Class.forName(driverName);
			con = DriverManager.getConnection(url, username, password);
			return "Connection Successful";
		} catch (ClassNotFoundException e) {
			return "Driver class not found: " + e.getMessage();
		} catch (SQLException e) {
			return "SQL Exception: " + e.getMessage();
		} finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
				}
			}
		}
	}

	@Override
	public String toString() {
		return "jdbcBean [driverName=" + driverName + ", url=" + url + ", username=" + username + ", password="
				+ password + "]";
	}
}
