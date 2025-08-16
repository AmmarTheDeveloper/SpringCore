package com.springframework.lifecycle.xml;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/lifecycle/xml/cfg.xml");
		ctx.registerShutdownHook();
		Object bean = ctx.getBean("SPECIAL_SAMOSA");
		
		
		System.out.println(bean.toString());
		
	}

}
