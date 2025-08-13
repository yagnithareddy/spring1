package com.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.spring.beans.jdbcBean;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("jdbc_config.xml");
		jdbcBean bean = context.getBean(jdbcBean.class);
		String result = bean.createConnection();
		System.out.println(result);
	}
}
