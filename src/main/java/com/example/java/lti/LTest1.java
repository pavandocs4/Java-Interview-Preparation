package com.example.java.lti;

public class LTest1 {
	public static void main(String[] args) {
		
		//input= 1234 op= 1
		int n=1234;    
		int sum=0;
		int op = digiSum(n, sum);
		System.out.println(op);
		
	}

	private static int digiSum(int n, int sum) {
		// TODO Auto-generated method stub
		if(n<10) {  //1234 
			return n;
		}
		 do{  //123 
			sum =sum+ n%10; //0= 0+4 = 4+3= 7+2 = 10
			n=n/10; //123 12 1 0 
		} while(n>9);
		n= sum;
		sum=0;
		return digiSum(n, sum);
	}
}
