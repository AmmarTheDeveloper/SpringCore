package com.springframework.expression;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("emp")
@Data
public class Employee {

	
//	Creating object in spring expression
	@Value("#{ new java.lang.String('Amir Khan') }")
	private String name;
	
	
//	Calculating  something in the expression
	@Value("#{ 10 + 20}")
	private int x;
	
//	Accessing static variable of a class
	@Value("#{ T(java.lang.Math).PI }")
	private double  PI;
	
	
//	boolean values in spring expression
	@Value("#{ 2 > 8 }")
	private boolean isAvailable;
	
	
//	Accessing static method in spring expression
	@Value("#{ T(java.lang.Math).sqrt(5) }")
	private int y;
	
}
