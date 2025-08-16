package com.springframework.standalone.collection;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class Employee {

	private String name;
	private Set<String> addresses;
	private Map<String,String> certification;
	private Properties properties;
	
	private List<String> phone;
	
}
