package com.java8DurgeshStreamExample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamCreationExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//empty stream
		
		Stream<Object> emptyStrem=Stream.empty();
		
		System.out.println(emptyStrem.count());
		System.out.println("_____________");
		
		
		//2. Stream from Collection
		
		List<String> laptops=new ArrayList<>();
		
		laptops.add("Mackbook pro");
		laptops.add("Hp 142565127");
		laptops.add("levono 73783");
		
		Stream<String> collectionStream=laptops.stream();
		
		System.out.println(collectionStream.count());
		System.out.println("_____________:________________________");
		
		//3 .Stream of array
		
		Stream<Integer> integerStream=Stream.of(4,7,9,34,6);
		System.out.println(integerStream.count());
		System.out.println("_____________:________________________");
		
		
		String studentName[] = {
				"ram","shyam","ravi","ratan"
		};
		
		Stream<String> arrayStream=Arrays.stream(studentName);
		System.out.println(arrayStream.count());
		
		System.out.println("_____________:builder_______________________");
		
		
		// 4.using builder to create stream
		
		Stream<Integer> integerStream1= Stream.<Integer>builder()
				.add(23)
				.add(78)
				.add(677)
				.build();
		System.out.println(integerStream1.count());
		
		System.out.println("_____________:generated_______________________");
		
		
		//5. creating stream using generate
		
		Stream<String> generatedStream=Stream.generate(()->"durgesh").limit(2);
		
		System.out.println("stream generated");
		System.out.println("count value" + generatedStream.count());
		System.out.println("_____________:iterator_______________________");
		
		//6. creating stream using iterate
		
		Stream<Integer> itrStream=Stream.iterate(100,(n)->n+2 ).limit(5);
	//	System.out.println(itrStream);
		
		itrStream.forEach(System.out::println);
		
		System.out.println("_____________:rangeSytream______________________");
		
//		7.creating stream using primitive stream
		
		IntStream rangeStream=IntStream.range(1, 10);
		rangeStream.forEach(System.out::println);
		
		
		IntStream chars="this is trsting".chars();
		chars.forEach((item)->{
			System.out.println((char)item);
		});
		
		
		
		
		
		
		
		
		
		
	}

}
