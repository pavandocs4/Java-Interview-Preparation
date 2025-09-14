package com.example.java.hcl.l2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//find the list of strings whose length is same. Ex {Rahul, Indu, Kapil, Sanu}
// op:-> List1= {Indu, Sanu} , List2= {Rahul, Kapil}
public class TestHclLTwo {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Rahul", "Sanu", "Indu", "Kapil");
		Map<Integer, List<String>> map = list.stream().collect(Collectors.groupingBy(String::length, Collectors.toList()));
		System.out.println(map);
	}
}
