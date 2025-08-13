package com.deloitte.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("oracle")
@Primary
public class OracleDatabase implements Database{
	
	@Override
	public String installDatabase() {
		return "install oracle DB to work";
	}

}
