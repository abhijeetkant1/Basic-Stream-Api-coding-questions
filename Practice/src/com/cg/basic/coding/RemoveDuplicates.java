package com.cg.basic.coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		List<Integer> a=Arrays.asList(1,2,2,3,6,9,10);
		List<String> strings=Arrays.asList("apple","orange","banana","apple","banana");
		String paragraph="Java is great. Java streams are powerful.";
        List<String> list=Arrays.stream(paragraph.split("\\W+")).distinct().collect(Collectors.toList());
        System.out.println(list);
//--------------------------------------------------------------------------------------------------------
		long removeDuplicate=a.stream().distinct().count();
		System.out.println(removeDuplicate);
//--------------------------------------------------------------------------------------------------------
		List<String> uniqueString=strings.stream().distinct().collect(Collectors.toList());
		System.out.println(uniqueString);
//--------------------------------------------------------------------------------------------------------   
		List<Integer> q1=a.stream().map(n->n%2==0?n*n:n).collect(Collectors.toList());
        System.out.println(q1);
//--------------------------------------------------------------------------------------------------------		
		List<Integer> evenNumber=a.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(evenNumber);
//--------------------------------------------------------------------------------------------------------	
		List<Integer> a2=a.stream().distinct().collect(Collectors.toList());
		System.out.println(a2);
//--------------------------------------------------------------------------------------------------------
// print only duplicate value		
	ArrayList<Integer> integers=new ArrayList<>(List.of(10,20,10,30,20));	
		Set<Integer>  integers2=new HashSet<>();
		
		integers.stream().filter(i->!integers2.add(i)).forEach(i->System.out.println(i));
//--------------------------------------------------------------------------------------------------------		
		List<Integer> list1=Arrays.asList(11,22,33,45,11);

		Set<Integer> list2=new HashSet<>();

		list1.stream().filter(i->!list2.add(i)).forEach(System.out::println);
		
	}
}
