package com.deloitte.jdbc.service;


import java.util.List;

import com.deloitte.jdbc.model.Account;

public interface IAccountService {
	
		
		public int addAccount(Account account);
		
		public int updateAccount(int id, double balance);
		
		List<String> getCustomerNames();
		
	}

