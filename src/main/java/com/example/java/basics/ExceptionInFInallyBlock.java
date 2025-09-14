package com.example.java.basics;

public class ExceptionInFInallyBlock {
	public static void main(String[] args) throws Exception {
		try {
			int a =10/10;
			System.out.println(a);
		} catch(NullPointerException e) {
			throw e;
		} finally {
			throw new Exception("This is from finally block");
		}
	}
}
