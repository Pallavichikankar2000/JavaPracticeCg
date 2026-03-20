package com.java.stringProgram;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.demo.stream.Emp;

public class EmployeeDetail {

	public static void main(String[] args) {
	
		List<Employee> emplist=Arrays.asList(new Employee(1, "pallavi", "it", 5000000),
				new Employee(2, "swati", "finance", 2000),
				new Employee(3, "rahul", "it", 67888),
				new Employee(4, "rahul", "it", 67888)
				);
		
		
		    Employee hihgest= emplist.stream().max(Comparator.comparing(Employee::getSalary)).get();
		    System.out.println(hihgest);
		    
		    Map<String, List<Employee>> map=emplist.stream().collect(Collectors.groupingBy(Employee::getDept));
System.out.println(map);//{it=[Employee [id=1, name=pallavi, dept=it, salary=5000000.0], Employee [id=3, name=rahul, dept=it, salary=67888.0]], finance=[Employee [id=2, name=swati, dept=finance, salary=2000.0]]}


        Employee highsal
        =emplist.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1)
        .findFirst().get();
        
        System.out.println(highsal);
        
        List<String> names =
                emplist.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(names);
        
        System.out.println("__________");
                emplist.stream().collect(Collectors.groupingBy(Employee::getSalary)).values().stream()
    .filter(e->e.size()>1).forEach(System.out::println);        
                
                
                System.out.println("___________");
	}

}
