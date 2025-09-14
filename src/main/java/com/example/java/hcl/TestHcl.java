package com.example.java.hcl;

public class TestHcl {
	
	public static void main(String[] args) {
		String name= "Pavan"; //v
		char[] chararr= name.toCharArray();
		int count=0;
		for(int i=0; i< chararr.length; i++) {
			if(!name.substring(i+1).contains(String.valueOf(chararr[i]))) {
				count++;
			}
			if(count==2) {
				System.out.println(chararr[i]);
				break;
			}
		}
	}

}
