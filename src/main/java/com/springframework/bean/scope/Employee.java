package com.springframework.bean.scope;

import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@ToString
public class Employee {
	
	private String name;
	private String address;
	private int salary;
	
}
