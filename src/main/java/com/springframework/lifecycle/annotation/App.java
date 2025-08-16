package com.springframework.lifecycle.annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/lifecycle/annotation/cfg.xml");
		ctx.registerShutdownHook();
		
		Object bean = ctx.getBean("chicken");
		System.out.println(bean.toString());
	}

}
