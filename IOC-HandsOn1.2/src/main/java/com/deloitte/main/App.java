package com.deloitte.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.deloitte.beans.Employee;

public class App {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Employee emp = context.getBean(Employee.class);
        emp.setEmpId(101);
        emp.setEmpName("yagnitha");

        System.out.println(emp); 

        context.close();
    }
}
