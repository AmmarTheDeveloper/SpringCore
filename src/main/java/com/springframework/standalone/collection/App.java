package com.springframework.standalone.collection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
//		Before using standalone collection
		
		ClassPathXmlApplicationContext cpx = new ClassPathXmlApplicationContext("com/springframework/standalone/collection/cfg.xml");
		Employee  bean = (Employee) cpx.getBean("emp1");
		System.out.println("Name: " + bean.getName());
		System.out.println("Addresses: " + bean.getAddresses());
		System.out.println("Address Collection Set Type: " + bean.getAddresses().getClass().getName());
		System.out.println("Certifications: "  + bean.getCertification());
		System.out.println("Certification Collection Map Type: " + bean.getCertification().getClass().getName());
		System.out.println("Properties: " + bean.getProperties());
		System.out.println("Phone nos: " + bean.getPhone());
		System.out.println("Phone no Collection List Type: " + bean.getPhone().getClass().getName());
		
		
		System.out.println("--------------------------------------------------------------");
		System.out.println("--------------------------------------------------------------");
		
		
		
		
//		After using standalone collection
		
		ClassPathXmlApplicationContext cpx2 = new ClassPathXmlApplicationContext("com/springframework/standalone/collection/standalone-cfg.xml");
		Employee bean2 = (Employee) cpx2.getBean("emp1");
		
		System.out.println("Name: " + bean2.getName());
		System.out.println("Addresses: " + bean2.getAddresses());
		System.out.println("Address Collection Set Type: " + bean2.getAddresses().getClass().getName());
		System.out.println("Certifications: "  + bean2.getCertification());
		System.out.println("Certification Collection Map Type: " + bean2.getCertification().getClass().getName());
		System.out.println("Properties: " + bean2.getProperties());
		System.out.println("Phone nos: " + bean2.getPhone());
		System.out.println("Phone no Collection List Type: " + bean2.getPhone().getClass().getName());
		
	}
	
}
