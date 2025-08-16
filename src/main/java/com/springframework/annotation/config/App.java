package com.springframework.annotation.config;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		Object bean = context.getBean("student");
		System.out.println(bean.toString());
		
		Object bean2 = context.getBean("chaprasi");
		System.out.println(bean2.toString());
	}
	
}
