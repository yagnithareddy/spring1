package com.deloitte.jdbc.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import com.deloitte.jdbc.model.Account;

@Component
public class AccountDao implements IAccountDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate template;

	@Override
	public int addAccount(Account account) {
		Map<String, Object> map = new HashMap<>();
		map.put("name", account.getCustomerName());
		map.put("bal", account.getBalance());
		map.put("ifsc", account.getIfscCode());
		map.put("type", account.getAccountType());
		return template.update(QueryConstants.INSERT_ACCOUNT_QUERY, map);
	}

	@Override
	public int updateAccount(int accNo, double balance) {
		Map<String, Object> map = new HashMap<>();
		map.put("bal", balance);
		map.put("accNo", accNo);
		return template.update(QueryConstants.UPDATE_ACCOUNT, map);

	}

	@Override
	public List<String> getCustomerNames() {
		// TODO Auto-generated method stub
		return null;
	}

}