package com.springframework.autowire.xml;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class Employee {

	private String name;
	private Address address;
	
	public Employee(Address address) {
		this.address = address;
		System.out.println("Constructor calledd");
		// TODO Auto-generated constructor stub
	}
	
}
