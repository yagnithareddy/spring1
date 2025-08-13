package com.deloitte.beans;

import org.springframework.stereotype.Component;

@Component
public class MYSQLDatabase implements Database{
	
	@Override
	public String installDatabase() {
		return "install MYSQL DB to create tables";
		
	}
	

}
