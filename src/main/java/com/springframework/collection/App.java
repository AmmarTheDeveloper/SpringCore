package com.springframework.collection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext ctx= new ClassPathXmlApplicationContext("com/springframework/collection/cfg.xml");
		
		Object bean = ctx.getBean("WaheedPune");
		System.out.println(bean.toString());
		
	}
	
}
