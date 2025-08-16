package com.springframework.constructor.injection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/springframework/constructor/injection/cfg.xml");
		
		Object bean = ctx.getBean("JavaQuestions");
		System.out.println(bean.toString());
		
		
//		Answer
		
		Object bean2 = ctx.getBean("JavaAnswers");
		System.out.println(bean2.toString());
		
	}
	
	
}
