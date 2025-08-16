package com.springframework.autowire.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import lombok.Getter;
import lombok.ToString;

public class Employee {

	private String name;
	
	private Address address;

	public void setName(String name) {
		this.name = name;
	}

//	@Autowired
//	@Qualifier("address")
	public void setAddress(Address address) {
		System.out.println("Setter called");
		this.address = address;
	}
	
	public Employee() {
		// TODO Auto-generated constructor stub
		System.out.println("Default constructor called");
	}
	
	public Employee(Address address) {
		this.address = address;
		System.out.println("Constructor called");
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", address=" + address + "]";
	}
	
	

	
}
