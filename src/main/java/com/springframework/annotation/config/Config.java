package com.springframework.annotation.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.springframework.annotation.config")
public class Config {
	
	@Bean
	public Address getAddress() {
		Address ad = new Address();
		ad.setStreet("Sakinaka tilak nagar");
		return ad;
	}
	
	@Bean(name= {"chaprasi", "pune" })
	public Employee getEmployee() {
		
		Employee emp = new Employee();
		emp.setName("waheed chaprasi");
		emp.setAddress(getAddress());
		return emp;
	}
}
