package com.example.interviewquestion;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateTest {

	public static void main(String[] args) {
	


//		 multiple customer c1,c2,c3 String
//
//		c1-p1 pan ,c2-p2 pan ,c3-p1 pan
//
//		find p1 count duplicate pan
//
//		p1 count 
//		
		
		
		Map<String,String> map=new HashMap<>();
		
		map.put("C1", "P1");
		map.put("C2", "P2");
		map.put("C3", "P1");
		
		
		//count pan using stream
		
		Map<String, Long> countMap=map.values()
				.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(countMap);
		
		countMap.entrySet().stream().filter(e->e.getValue()>1)
		.forEach(x-> System.out.println(x.getKey() + "=" + x.getValue()));
		
//		{P1=2, P2=1}
//		P1=2
//		

//
//		       Map<String,Long> map=         s1.entryset().filter(e->e.getvalue()>1).map(e-.e.getvalue()).get
//		                    
//		         sysout(map);


		//reverse string

//
//		  String str1=   pallavi chikankar
//
//		               
//		 String rev="";
//		                    
//		                    for(int i=str1.length-1;i>=0;i--){  r
//
//		                            rev=rev+str1.charAt(i);
//		}
//		sysout(rev);
//
//		               

		
		
	}

}
