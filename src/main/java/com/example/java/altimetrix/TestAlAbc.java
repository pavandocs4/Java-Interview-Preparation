package com.example.java.altimetrix;

import java.util.stream.IntStream;

public class TestAlAbc {
	
	/*
	 * Decode String Input: s = "2 [abc]3 [cd]ef" Output: "abcabccdcdcdef"
	 */
	// identify no and bracket
	// repeate the string
	
	//
	
	public static void main(String[] args) {
		String str ="2[abc]3[cd]ef";
		for(int i=0; i< str.length(); i++) {
			if(isNum(str.charAt(i))) {
				String str1="";
				int count=0;
				for(int j=i+1; j< str.length()-i+1; j++){
					if(!(str.charAt(j) == '[') || !(str.charAt(i) == ']')) {
						str1 = str1.concat(String.valueOf(str.charAt(j)));
						count++;
						i++;
					} else {
						i++;
					}
				}

				str1.chars().forEach(System.out::print);
			}
		}
	}

	private static boolean isNum(char ch) {
		// TODO Auto-generated method stub
		return Character.isDigit(ch);
	}
}
