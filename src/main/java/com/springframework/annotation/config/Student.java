package com.springframework.annotation.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;


@Data
@Component
public class Student {

	@Value("ammar ansari")
	private String name;
	
	@Value("ammarthedeveloper@gmail.com")
	private String email;
	
	
	@Value("100000")
	private int salary;
	
}
