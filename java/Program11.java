package com.java;

import java.util.HashMap;
import java.util.Map;

public class Program11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//reverse string
		
		String name="pallavi";
		 String rev="";
		 
		 for(int i=name.length()-1;i>=0;i--) {
			 
			 rev=rev+name.charAt(i);
		 }
				System.out.println(rev);
		
		System.out.println("-------------------------");
//	/==================================REVERSE THE SENTENCE============================================================
		
		String str="Magonbo Khush hua";
		
		StringBuilder answer=new StringBuilder();
		
		String[] arr=str.split("");
		
		for(int i=str.length()-1;i>=0;i--) {
			
			answer.append(arr[i]);

			if(i!=0) {
				answer.append("");
			}
			
		}
		System.out.println(answer);
		
	System.out.println("______________________________________________________");
	
	////=======================================================================================
	
	String name1="Rohann";
	
	Map<Character, Integer> map=new HashMap<Character, Integer>();
	
	for(int i=0;i<name1.length();i++) {
		
	char ch= name1.charAt(i);
	
	if(map.containsKey(ch)) {
		map.put(ch, map.get(ch) +1);
		
	}
	else {
		map.put(ch, 1);
	}
	}
	System.out.println(map);
	
	
	System.out.println("___________________________________________________________");
	
	//remove vowels
	
	
	String input1="Chak De India";
	
	StringBuilder result=new StringBuilder();
	
	for(int i=0;i<input1.length();i++) {
		
		char ch=input1.charAt(i);
		
		if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u' ||  ch=='A' || ch=='E' || ch=='O' || ch=='I' || ch=='U')
		{
			continue;
		}
		
		else {
			result.append(ch);
		}
	}
	System.out.println(result);//Chk D nd
}
}