package com.example.java.persistent;

public class StringTest {
	
	public static void main(String[] args) {

		//abcde**fg*h
		String str = "abcde**fg*h"; //11
		// at i=5 remove i and i-1, 9 -> str = abcd*fg*h  i = i-2              abcde**fg*h abcde**fg*h
		
		for(int i=0; i<str.length();i++) {
			if(str.charAt(i) == '*') {
				str= str.substring(0, i-1)+ str.substring(i+1, str.length());
				i=i-2;
			}
		}
		System.out.println(str);
	}

}
