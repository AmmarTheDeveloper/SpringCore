package com.springframework.constructor.injection;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.ToString;


@AllArgsConstructor
@ToString
public class Answer {

	private int id;
	private List<String> answer;
	private Question q;
	
	
}
