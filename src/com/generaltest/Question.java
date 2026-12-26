package com.generaltest;

public record Question(int id, String question) {

	private static int lastId;
	Question{
		this.id = ++lastId;
		this.question = (question == null || question.length()<10)?question : "What ?";
	}

}
