package com.springframework.bean.scope;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		// By default scope is set to singleton means whenever we get bean we get the object which was created first time when we asked
		// we can set the scope by two ways by annotation and by xml
		// for now i have only done the by xml if needed it is simple just add the @Scope("scope_name") after @Component and make sure to add context:component-scan in the config xml if using annotation
		
		// Bean Scope: Singleton
		
		ClassPathXmlApplicationContext cpx = new ClassPathXmlApplicationContext("com/springframework/bean/scope/cfg.xml" , "com/springframework/bean/scope/prototype_config.xml");
		Employee bean = cpx.getBean("emp",Employee.class);
		System.out.println(bean.hashCode());
		
		Employee bean2 = cpx.getBean("emp", Employee.class);
		System.out.println(bean.hashCode());
		
		// Bean Scope: Prototype
		
		Employee bean3 = cpx.getBean("emp2",Employee.class);
		System.out.println(bean3.hashCode());
		
		Employee bean4 = cpx.getBean("emp2", Employee.class);
		System.out.println(bean4.hashCode());
		
		
	}

}
