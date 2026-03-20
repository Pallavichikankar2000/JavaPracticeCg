package com.java8.stringProgram;

import java.util.Arrays;

public class IsAnagramProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s1="listen";
		String s2="silent";
		
		 boolean isAnagram=Arrays.equals(s1.chars().sorted().toArray(),
				 s2.chars().sorted().toArray());
		 
		 System.out.println(isAnagram);
	}

}
