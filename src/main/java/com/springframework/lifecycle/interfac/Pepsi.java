package com.springframework.lifecycle.interfac;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Pepsi implements InitializingBean,DisposableBean{
	
	private int price;
	
	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		System.out.println("Setting price");
		this.price = price;
	}


	public Pepsi() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Initialized");
	}
	
	@Override
	public void destroy() throws Exception {
		System.out.println("Destroyed");
	}
		
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Pepsi [price=" + this.price + "]";
	}

}