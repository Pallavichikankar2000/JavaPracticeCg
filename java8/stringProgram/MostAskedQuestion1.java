package com.java8.stringProgram;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostAskedQuestion1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
               String str="madam";
               String rev="";
               for(int i=str.length()-1;i>=0;i--) {
            	   rev=rev+str.charAt(i);
               }
		
		System.out.println(rev);      //
		
		if(str.equals(rev)) {
			System.out.println("palindome no");
		}
		else {
			System.out.println("not palindrome no");
		}
		
		//anagram
		String s1="listen";
		String s2="silent";
		
		 char a[]=s1.toCharArray();
		          char b[]= s2.toCharArray();
		          
		          Arrays.sort(a);
		          Arrays.sort(b);
		          
		        if(Arrays.equals(a, b)) {
		        	System.out.println("anagram");
		        }else {
		        	System.out.println("not anagram");
		        }
		          
		String str1="stress";
//		   Map<Character,Long> map=str1.chars().mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
//		System.out.println(map);
//		
//		
//	Character c=	map.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
//		System.out.println(c);
		
		   
		Map<Character, Long> c=str1.chars().mapToObj(e->(char) e).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		
		
		Character c2=c.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
		System.out.println(c2);
	}

}
