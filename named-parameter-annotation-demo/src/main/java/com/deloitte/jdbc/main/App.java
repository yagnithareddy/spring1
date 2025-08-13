package com.deloitte.jdbc.main;

import java.util.List;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.deloitte.jdbc.config.AppConfig;
import com.deloitte.jdbc.model.Account;
import com.deloitte.jdbc.service.AccountService;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		AccountService service = context.getBean(AccountService.class);

		
		/*
		 * Account account = new Account("Yagnitha", 30000, "SBI0122", "SALARY"); int
		 * result = service.addAccount(account); System.out.println(result +
		 * " record(s) has been added to the backend..!!");
		 */
		  
		  
		  List<String> customers = service.getCustomerNames();
	      System.out.println(customers);
		 

		// update call
		/*
		 * int result = service.updateAccount(1, 82500.980); System.out.println(result +
		 * " record(s) has been updated in the backend..!!");
		 */


		/*
		 * //insert logic Account account = new Account("Yagnitha", 76000.234,
		 * "SBI00123", "Salary"); int result = service.addAccount(account);
		 * System.out.println(result+ " record(s) has been added to the backend!!");
		 */

		// create table call
		/*
		 * service.createAccountMaster(); System.out.println("Table create in DB..!!");
		 */

		context.close();
	}
}
