package com.springframework.stereotype.annotation;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.ToString;

@ToString
@Component("emp1")
public class Employee {
	
	@Value("Ammar Ansari")
	private String name;
	
	@Value("ammarthedeveloper@gmail.com")
	private String email;
	
	@Value("#{addresses}")
	private List<String> address;	
}
