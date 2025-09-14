package com.example.java.coforge;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class TestC1 {
	public static void main(String[] args) {
		
		/*
		 * Write a program Sorting a HashMap according to value ("Akshay",30);
		 * ("Kinja",22); ("Vrajesh",11); ("Himanshu",45);
		 */
		
		Map<String, Integer> map = new HashMap<>();
		map.put("Kinja",22);
		map.put("Akshay",30);
		map.put("Vrajesh",11);
		map.put("Himanshu",45);
		Map<String, Integer> newmap = new HashMap<>();
				
				map.entrySet().stream().sorted((a,b) -> a.getValue()-b.getValue()).forEach(System.out::print);
				
			
	}

}
