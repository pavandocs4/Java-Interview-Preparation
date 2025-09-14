package com.example.java.altimetrix;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Testbbvk {

	/*
	 * Reverse every subarray formed by consecutive K element
	 * 
	 * input: arr[] = [1, 2, 3, 4, 5, 6, 7, 8, 9,10], K = 3
	 * 
	 * Output: 3, 2, 1, 6, 5, 4, 9, 8, 7,11,10
	 * 
	 */
	public static void main(String[] args) {
		
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9,10,11};
		
		//IntStream.range(0, arr.length).
		int k=3;
		for(int i=0; i<arr.length; i++) {
			int[] arr1 = new int[k]; 
			for(int j=0 ; j < k && i< arr.length ;j++) {
				arr1[j] = arr[i];
				i++;
			}
			i--;
			printRevArr(arr1);
		}
	}

	private static void printRevArr(int[] arr1) {
		// TODO Auto-generated method stub
		IntStream.range(0, arr1.length).map(key -> arr1[arr1.length-1-key]).forEach(System.out::print);
	}
	
	
}
