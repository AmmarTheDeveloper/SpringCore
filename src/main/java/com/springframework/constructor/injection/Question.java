package com.springframework.constructor.injection;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class Question {

	private int qId;
	private List<String> question;
	
}
