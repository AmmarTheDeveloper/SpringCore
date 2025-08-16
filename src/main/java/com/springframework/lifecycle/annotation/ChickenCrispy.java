package com.springframework.lifecycle.annotation;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/* in starting i was using lambok but was getting error because by default it was generating the setExtraSchezwan and isExtraSchezwan for setter and getter but spring expects same name as the variable name like setIsExtraSchezwan and getIsExtraSchezwan */ 

@ToString
public class ChickenCrispy {
	
	private int price;
	private boolean isExtraSchezwan;
	
	
	
	@PostConstruct
	public void init() {
		System.out.println("Initialized");
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("Destroyed");
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setIsExtraSchezwan(boolean isExtraSchezwan) {
		this.isExtraSchezwan = isExtraSchezwan;
	}

	public int getPrice() {
		return price;
	}

	public boolean getIsExtraSchezwan() {
		return isExtraSchezwan;
	}
	
	

}
