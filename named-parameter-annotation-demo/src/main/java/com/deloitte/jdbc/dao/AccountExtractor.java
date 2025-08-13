package com.deloitte.jdbc.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import com.deloitte.jdbc.model.Account;

public class AccountExtractor implements ResultSetExtractor<List<Account>> {

	@Override
	public List<Account> extractData(ResultSet rs) throws SQLException, DataAccessException {
		// TODO Auto-generated method stub
		
		List<Account> accountsList = new ArrayList<>();
		while(rs.next()) {
			Account account = new Account(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getString(4), rs.getString(5));
			accountsList.add(account);
		}
		return accountsList;
	}

}

