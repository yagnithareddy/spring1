package com.deloitte.jdbc.dao;

public interface QueryConstants {
	
	
	String INSERT_ACCOUNT_QUERY = "insert into account_master1(customer_name, balance, ifsc_code, account_type) values(:name, :bal, :ifsc, :type)";
	
	String UPDATE_ACCOUNT = "update account_master1 set balance=:bal where account_number=:accNo";
	
	String SELECT_CUSTOMER_NAMES_WITH_BALANCE = "select customer_name from account_master1 where balance > 50000";

}
