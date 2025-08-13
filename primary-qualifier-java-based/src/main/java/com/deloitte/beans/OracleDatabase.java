package com.deloitte.beans;
 
public class OracleDatabase implements Database{
 
	@Override
	public String installDatabase() {
		return "install oracle DB to work";
	}
 
}