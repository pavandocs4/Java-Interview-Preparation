package com.example.java.infy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayEx {
	public static void main(String[] args) {
		//age>30
		
		List<Employe> empList= getEmpList();
		List<Person> personList= getPersonList();
		
		//empList.stream().map(em -> em.getAge()).max((a,b) -> Integer.compare(a, b));
		
		personList.stream().filter(per-> per.getAge() > empList.stream().mapToInt(emp-> emp.getAge()).max().getAsInt()).forEach(System.out::println);
		
		
		//empList.stream().collect(Collectors.groupingBy(null))
		
		//personList.stream().filter(val -> val.getAge()>30).forEach(System.out::println);
		
		
	}
	
	static List<Employe> getEmpList(){
		return Arrays.asList(new Employe(1, "Rahul", 50)
				, new Employe(2, "Akash", 20)
				, new Employe(3, "Piya", 30),
				new Employe(4, "Saket", 40));
	}
	
	//{50,20,30,40}   {55, 65, 23, 40} -? 55 65
	
	static List<Person> getPersonList(){
		return Arrays.asList(new Person(1, "Kiya", 55)
				, new Person(2, "Nikita", 65)
				, new Person(3, "Nikesh", 23),
				new Person(4, "Pritesh", 40));
	}
}


class Person{
	int id;
	String name;
	int age;
	
	public Person(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
	
	
}

class Employe {
	int id;
	String name;
	int age;
	
	
	public Employe(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Employe [id=" + id + ", name=" + name + ", age=" + age + "]";
	}

}
