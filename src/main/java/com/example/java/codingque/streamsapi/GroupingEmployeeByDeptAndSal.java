package com.example.java.codingque.streamsapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupingEmployeeByDeptAndSal {
	public static void main(String[] args) {
		List<Employee> empList =  getEmpList();
		Map<String, List<Employee>> map= employeeByDeptAndSal(empList);
		
		map.forEach((a, b) -> System.out.print("dept:"+a+ ", employees:" +b ));
				
				
				/*empList.stream().collect(Collectors.groupingBy(
				Employee::getDept, Collectors.collectingAndThen(
						Collectors.toList(), list -> list.stream().sorted((a, b) -> (int) (a.getSal() - b.getSal()))
						.limit(2).collect(Collectors.toList())
						)));
		map.forEach((dept, emp) -> {
			
		});*/
		
		
		//empList.stream().collect(Collectors.groupingBy(Employee::getSal, Collectors.maxBy()));
	}

	private static Map<String, List<Employee>> employeeByDeptAndSal(List<Employee> empList) {
		Map<String, List<Employee>> map= empList.stream().collect(Collectors.groupingBy(Employee::getDept,
				Collectors.collectingAndThen(Collectors.toList() , list ->  list.stream()
						.sorted((a, b) ->(int) (a.getSal()- b.getSal()))
						.distinct()
						.limit(2)
						.skip(1)
						.collect(Collectors.toList())
								)));
		return map;
	}

	public static List<Employee> getEmpList() {
		return Arrays.asList(new Employee(1, "Ajay Rao", "IT", 230000),
				new Employee(2, "Rahul Band", "SERVICE", 250000), new Employee(3, "Pritam Kedar", "IT", 330000),
				new Employee(4, "Ishan Sharma", "SERVICE", 235000), new Employee(5, "Om Dehare", "ADMIN", 230000));
	}
}

class Employee {
	int id;
	String name;
	String dept;
	long sal;

	public Employee(int id, String name, String dept, long sal) {
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.sal = sal;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public void setSal(long sal) {
		this.sal = sal;
	}

	public int getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public String getDept() {
		return this.dept;
	}

	public long getSal() {
		return this.sal;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", sal=" + sal + "]";
	}
	
	
}
