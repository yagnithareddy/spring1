package com.spring.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.spring.beans.Order;

public class Main
{
    public static void main(String[] args) {
    	ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
    	Order order=context.getBean(Order.class);
    	System.out.println(order);
    
  
    }
}
