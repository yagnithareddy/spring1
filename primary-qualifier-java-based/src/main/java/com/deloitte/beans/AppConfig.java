package com.deloitte.beans;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;


@Configuration
@ComponentScan(basePackages = "com")
@ImportResource("beans.xml")
public class AppConfig {
	
	@Bean(name="arora")
	public OracleDatabase getOracleDatabase() {
		return new OracleDatabase();
	}
	
	@Bean
	public DatabaseFactory getDatabaseFactory() {
		return new DatabaseFactory();
	}

}
