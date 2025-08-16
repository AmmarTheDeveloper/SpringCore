package com.springframework.lifecycle.interfac;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/lifecycle/interfac/cfg.xml");
		
		ctx.registerShutdownHook();
		
		Object bean = ctx.getBean("Pepsi");
		System.out.println(bean.toString());
	}
	
}
