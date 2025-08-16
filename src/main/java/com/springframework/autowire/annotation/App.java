package com.springframework.autowire.annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/autowire/annotation/cfg.xml");
		
		Object bean = ctx.getBean("employee");
		System.out.println(bean.toString());

	}

}
