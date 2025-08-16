package com.springframework.stereotype.annotation;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext cpx = new ClassPathXmlApplicationContext("com/springframework/stereotype/annotation/cfg.xml");
		Object bean = cpx.getBean("emp1");
		System.out.println(bean.toString());


	}

}
