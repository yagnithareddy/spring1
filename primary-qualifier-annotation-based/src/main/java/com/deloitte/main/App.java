package com.deloitte.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.deloitte.beans.DatabaseFactory;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args )
    {
       AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
       context.scan("com");
       context.refresh();
       DatabaseFactory factory = context.getBean(DatabaseFactory.class);
       System.out.println(factory.callInstall());
    }
}
