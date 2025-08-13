package com.deloitte.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


public class DatabaseFactory {
	
	@Autowired
	@Qualifier("mysql")
	Database database;
	
	public String callInstall() {
		return database.installDatabase();
	}

}
