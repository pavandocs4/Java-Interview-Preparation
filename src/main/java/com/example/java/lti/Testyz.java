package com.example.java.lti;

import java.util.Scanner;
import java.util.stream.IntStream;

public class Testyz { //6600 600
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter x and y: ");
		int x= sc.nextInt();
		int y= sc.nextInt();
		int val = x/y;
		int mod = x%y;
		IntStream.range(0, x/y).forEach(p -> System.out.println(y));
		System.out.println(mod);
	}

}
