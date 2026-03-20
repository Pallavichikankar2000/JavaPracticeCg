package com.example.demo.array;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeDetaik {

	public static void main(String[] args) {
	
		List<Employee> emplist=new ArrayList<>();
		
		emplist.add(new Employee(1,"pallavi",800000,"cse",23));

		emplist.add(new Employee(2,"pallavi",10000,"cse",23));
		
		emplist.add(new Employee(3, "rohan", 4578, "hr", 25));
		
		
		   Employee max=  emplist.stream().max(Comparator.comparing(Employee::getSalary)).get();
		   System.out.println(max);
		
	}

}
