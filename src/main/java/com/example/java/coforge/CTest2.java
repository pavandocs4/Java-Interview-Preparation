package com.example.java.coforge;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;

public class CTest2 {
	public static void main(String[] args) {
		List strList= new ArrayList();
		strList.add("ABC");
		strList.add(1);
		System.out.println(strList);
		
		Vector vt= new Vector();
		vt.addElement("Avcg");
		vt.addElement(2);
		System.out.println(vt);
		
		LocalDate dt1= LocalDate.of(1994, 4 , 1);
		LocalDate dt2= LocalDate.of(1994, 4 , 1);
		
		System.out.println("equals test:" +dt1.equals(dt2));
		
		Person p = new Person("Pavan", 1, LocalDate.of(1994, Month.MARCH, 24));
		Person p1=  new Person("Pavan", 1, LocalDate.of(1994, Month.MARCH, 24));
		System.out.println(p == p1);
		
		
		Set<String> testSet= new HashSet<>();
		testSet.add("ABC");
		System.out.println("Tset set:"+testSet.add("ABC"));
	}

}

class Person{
	String name;
	int id;
	LocalDate dob;
	
	@Override
	public int hashCode() {
		return Objects.hash(dob, id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return Objects.equals(dob, other.dob) && id == other.id && Objects.equals(name, other.name);
	}

	Person(String name, int id, LocalDate dob){
		this.name= name;
		this.id=id;
		this.dob= dob;
	}
	
	
	
	/*
	 * @Override public boolean equals() { return false;
	 * 
	 * }
	 */
}
