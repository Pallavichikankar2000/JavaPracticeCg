package com.java8Practice;

import java.util.Set;

public class ForEach {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Set<String> set=Set.of("pallavvi","ravi","ronak");

            set.forEach(item -> {
            System.out.println(item.length());
            System.out.println(item);
            }
            		);
	}

}
