package com.example.java.persistent;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import ch.qos.logback.core.recovery.ResilientSyslogOutputStream;

public class PTest1 {
	public static void main(String[] args) {

		
		/*
		 * Que:
		 * 
		 * Que1> what is level 1 and level2 chche in JPA Que2> how to implement
		 * the @transactional annotation if need to transact the data within a multiple
		 * service QUe3> What are the design pattenrs apart from SAGA 4> what if we
		 * remove the annotation @service, @repo, @controller and used @component insted
		 * of this. 5> What is circuit breaker design pattern. 6> what is the event
		 * partitioning in kafka 7> what is git merge and git rebase? 8> how to use
		 * propagation in transactional 9> what is the easiest way to find a record from
		 * lakcs of record in db.
		 */
		
		
		
		/*
		 * Input str = abcde**fg*h o/p = abcfh  abcd*fg*h
		 */
		
		/*
		 * String str = "abcde**fg*h"; //11 for i= 5 >
		 * 
		 * //str.chars().mapToObj(val-> (char) val).filter(null) //String strNew= "";
		 * for(int i=0; i<str.length()-1; i++) {
		 * 
		 * if(str.charAt(i) == '*') { str = str.substring(0, i-2) + str.substring( i+1,
		 * str.length()-1 ); } }
		 * 
		 * System.out.println(str);
		 *
		 */
		
		
		/*
		 * list = 1,2,4,4,10,5,6,2,9  o/p = 4,2
		 */
		
		/*
		 * List<Integer> intList = Arrays.asList(1,2,4,4,10,5,6,2,9); Map<Integer, Long>
		 * map = intList.stream() .collect(Collectors.groupingBy(Function.identity(),
		 * Collectors.counting()));
		 * 
		 * map.forEach((a,b) ->{ if(b>1) System.out.println(a);});
		 */
		
		
	}
}
