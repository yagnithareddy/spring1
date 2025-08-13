package com.deloitte.jdbc.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.deloitte.jdbc.dao.AccountDao;
import com.deloitte.jdbc.model.Account;

@Component
public class AccountService implements IAccountService {

	@Autowired
	AccountDao accountDao;
	 


	@Override
	public int addAccount(Account account) {
		// TODO Auto-generated method stub
		return accountDao.addAccount(account);
	}
	
	@Override
	public int updateAccount(int id, double balance) {
		return accountDao.updateAccount(id,balance);
	}

	@Override
	public List<String> getCustomerNames() {
		// TODO Auto-generated method stub
		return accountDao.getCustomerNames();
	}

}
