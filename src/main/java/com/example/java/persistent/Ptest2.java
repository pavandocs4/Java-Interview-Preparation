package com.example.java.persistent;

public class Ptest2 {
	public static void main(String[] args) {
		/*
		 * I/p {}[]() 0/p = true
		 */
		
		// I/p  {()]}
		// o/p false
		
		String str = "{}[]()";  // char, char+1 if not 
		//{[()]}   
		//o/ p = true
		if(str.length()%2 != 0) {
			System.out.println(false); 
		}
		String str1 ="{[()]}"+str;
		//System.out.println(str1);
		//int count 
		/*
		 * boolean flag =false; for(int i=0; i<str.length()-1; i++) { int val =
		 * str.charAt(i); for(int j= i+1; j< str.length(); j++) { if(str.charAt(j) ==
		 * val+1) { flag =true; str= str.replace(charAt(j), ) } else flag = false; } }
		 */
	}
}
