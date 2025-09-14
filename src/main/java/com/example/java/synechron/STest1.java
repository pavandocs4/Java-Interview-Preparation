package com.example.java.synechron;

public class STest1 {
	public static void main(String[] args) {
		A val = new B();
		try {
			//System.out.println(A.a);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class A{
	int a=10;
}

class B extends A{
	int a =20;
}
