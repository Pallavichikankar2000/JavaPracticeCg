package com.java8.stringProgram;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String name="pallavi";
        
        Map<Character,Long> map=name.chars().mapToObj(c->(char) c)
        		.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        
        System.out.println(map);
        		System.out.println("_________________________________________________");
        //first non repeated character
        
       Character c= map.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
        System.out.println(c);
        System.out.println("_________________________________________________");
        //duplicate character only one
        
        
            Character p=  map.entrySet().stream().filter(e->e.getValue()>1).map(e->e.getKey()).findFirst().get();
            System.out.println(p);
            System.out.println("_________________________________________________");
            
//all duplicate character
              map.entrySet()
            		.stream().
            		filter(e->e.getValue()>1).forEach(e->System.out.println(e.getKey()));
            
              System.out.println("_________________________________________________");
        
	}

}
