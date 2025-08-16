package com.springframework.constructor.ambiguity;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/constructor/ambiguity/cfg.xml");
		
		Object bean = ctx.getBean("calc");
		
		System.out.println(bean.toString());
	}


}


