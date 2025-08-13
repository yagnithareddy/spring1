package com.deloitte.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DatabaseFactory {
	
	@Autowired
	@Qualifier("arora")
	Database database;
	
	public String callInstall() {
		return database.installDatabase();
	}

}
