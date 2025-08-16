package com.springframework.constructor.ambiguity;

import lombok.ToString;

@ToString
public class Calculator {

	
	private int x;
	private int y;

	public Calculator(double x,double y) {
		this.x= (int) x;
		this.y=(int) y;
		
		System.out.println("Double called");
	}
	
	public Calculator(int x, int y) {
		this.x = x;
		this.y = y;
		
		System.out.println("Int Called");
	}
	
	
	

}
