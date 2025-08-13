package com.deloitte.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.Arrays;
import com.deloitte.beans.EmployeeAddress;

@Configuration
public class AppConfig {

	@Bean(initMethod = "init", destroyMethod = "destroy")
    @Scope("singleton")
	public EmployeeAddress employeeAddress() {
		EmployeeAddress addr = new EmployeeAddress();
		addr.setState("Telangana");
		addr.setCity("Hyderabad");
		return addr;
	}

	@Bean
	public java.util.List<String> hobbies() {
		return Arrays.asList("Reading", "Gaming", "Music");
	}
}
  