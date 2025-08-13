package com.deloitte.jdbc.dao;


import java.util.List;

import com.deloitte.jdbc.model.Account;

public interface IAccountDao {
	
	
	public int addAccount(Account account);
	
	public int updateAccount(int id, double balance);
	
	List<String> getCustomerNames();
	

}
