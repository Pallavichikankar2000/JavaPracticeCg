package com.example.demo.interfaces;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeMain {

	public static void main(String[] args) {
	
		List<Employee> emplist=new ArrayList<>();
		
		emplist.add(new Employee(1, "pallavi","it" , 50000));

		emplist.add(new Employee(2, "swati","it" , 8000));
		
	
	emplist.add(new Employee(3, "shivani","mba" , 40000));
	

emplist.add(new Employee(4, "harshal","gov" , 60000));
emplist.add(new Employee(5, "harsh","gov" , 60000));

          emplist.stream().collect(Collectors.groupingBy(Employee::getSalary))
          .values().stream().filter(list->list.size()>1)
        		  .forEach(System.out::println);
          
          
			
		Employee secsalary=emplist.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1)
		.findFirst().get();
		
		System.out.println(secsalary);
 
		          double avg=emplist.stream().collect(Collectors.averagingDouble(Employee::getSalary));
System.out.println(avg);


//highest salary in each department


          Map<String,Optional<Employee>> map= emplist.stream().collect(Collectors.groupingBy(Employee::getDep,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
          System.out.println(map);
	}

}
