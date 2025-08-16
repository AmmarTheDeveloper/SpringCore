package com.springframework;

import java.util.Collection;
import java.util.Collections;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
	public static void main( String[] args )
    {	
    	
    	
    	ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/cfg.xml");
    	
    	Student data = ctx.getBean(Student.class,"AmmarData");
    	Student data2 = (Student) ctx.getBean("AmmarData");
    	
    	System.out.println(data);
    	System.out.println(data2);
    	
    }
}
