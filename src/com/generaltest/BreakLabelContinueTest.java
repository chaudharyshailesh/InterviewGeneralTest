package com.generaltest;

public class BreakLabelContinueTest {

	public static void main(String[] args) {
		char [][] matrix = {
				{'A','B','C','D','E'},
				{'F','G','H','I','J'},
				{'K','L','M','N','O'},
				{'P','Q','R','S','T'},
				{'U','V','W','X','Y'}
		};
		StringBuilder sb = new StringBuilder();
		outerLoopLabled:for(char [] row : matrix) {
			for(char value : row) {
				if(value=='C') {continue;}
				if(value == 'H') {continue outerLoopLabled; }
				if(value == 'M') {break;}
				if(value == 'R') {break outerLoopLabled;}
				sb.append(value);
			}
			sb.append("\n");
			
		}
		System.out.println(sb.toString());

	}

}
