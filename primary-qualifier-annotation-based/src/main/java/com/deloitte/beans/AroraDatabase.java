package com.deloitte.beans;

import org.springframework.stereotype.Component;

@Component("arora")
public class AroraDatabase implements Database {

	@Override
	public String installDatabase() {
		return "install Arora";
	}

}