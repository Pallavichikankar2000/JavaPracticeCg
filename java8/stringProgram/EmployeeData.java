package com.java8.stringProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = Arrays.asList(

			    new Employee(101, "Rita", 60000, "IT"),
			    new Employee(102, "Amit", 45000, "HR"),
			    new Employee(103, "Sneha", 75000, "IT"),
			    new Employee(104, "Rahul", 50000, "Finance"),
			    new Employee(105, "Pooja", 90000, "IT"),
			    new Employee(106, "Vikas", 40000, "HR"),
			    new Employee(107, "Neha", 85000, "Finance"),
			    new Employee(108, "Suresh", 30000, "Support"),
			    new Employee(109, "Anita", 55000, "Support"),
			    new Employee(110, "Karan", 55000, "IT")

			);

	//	Filter employees with salary > 50,000
		List<Employee> result =
		    employees.stream()
		             .filter(e -> e.getSalary() > 50000)
		             .collect(Collectors.toList());

System.out.println(result);


       Employee maxsalary=    employees.stream().max(Comparator.comparing(Employee::getSalary)).get();
       System.out.println(maxsalary);
       
       employees.stream()
       .collect(Collectors.groupingBy(Employee::getSalary))
       .values().stream().filter(list->list.size()>1).forEach(System.out::println);
       
       
       
       
;	}

}
