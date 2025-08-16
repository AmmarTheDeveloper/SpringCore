package com.springframework.expression;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext cpx = new ClassPathXmlApplicationContext("com/springframework/expression/cfg.xml");
		Object bean = cpx.getBean("emp");
		System.out.println(bean.toString());
		
	}
	
}
