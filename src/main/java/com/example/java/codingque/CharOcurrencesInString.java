package com.example.java.codingque;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharOcurrencesInString {
	public static void main(String args[]) {
		String str= "Java Interview Today";
		String strNew="";
		String[] strArr= str.split(" ");
		for(int k=0 ; k<strArr.length; k++) {
			strNew= strNew+ strArr[k];
		}
		strNew= strNew.toLowerCase();
		char[] arr= strNew.toCharArray();
		Set<Character> st= new HashSet<>();
		Map<String, Integer> op= new HashMap<String, Integer>();
		for(char a: arr) {
			if(st.add(a)) {
				op.put(String.valueOf(a), 1);
			} else{
				op.put(String.valueOf(a), op.get(String.valueOf(a))+1);
			}
		}
		
		System.out.println("By conventional logic: >>>>>>> "+op);
	
		
		  Map<Character, Long> charCountMap = strNew.chars()  // Convert string to IntStream
		            .mapToObj(c -> (char) c)  // Convert int values (ASCII) to characters
		            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));  // Group by character and count occurrences

		        // Print the results
		        charCountMap.forEach((character, count) -> {
		            System.out.println("Character '" + character + "' appears " + count + " times.");
		        });
	}
}
