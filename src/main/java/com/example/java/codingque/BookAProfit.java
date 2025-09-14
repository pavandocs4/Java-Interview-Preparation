package com.example.java.codingque;


public class BookAProfit {
	public static int maxProfit(int[] prices) {
		// If the array is empty or has only one element, no profit can be made
		if (prices == null || prices.length < 2) {
			return 0;
		}

		int maxProfit = 0;

		// Traverse through the array and calculate profit
		for (int i = 1; i < prices.length; i++) {
			// If the current price is greater than the previous price, buy at the previous
			// price and sell at the current price
			if (prices[i] > prices[i - 1]) {
				maxProfit += prices[i] - prices[i - 1];
			}
		}

		return maxProfit;
	}

	public static void main(String[] args) {
		// Sample test case
		int[] prices = { 7, 1, 5, 3, 6, 8 }; // Buy at 1, sell at 5; Buy at 3, sell at 6.
		int profit = maxProfit(prices);
		System.out.println("Maximum Profit: " + profit); // Expected output: 7 (5-1 + 6-3)
		int buyPrice=prices[0];
		int maxProf=0;
		for (int price: prices) {
			int prof= (price-buyPrice);
			maxProf= prof > 0 ? (maxProf+prof) :  maxProf; //4+3
			buyPrice= price; //1, 5, 3, 6
			//System.out.println("maxProf: "+maxProf);
			//System.out.println("buyPrice: "+buyPrice);
		}
		System.out.println("Max prof is:"+maxProf);
	
	}
	

}
