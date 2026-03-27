package com.cg.basic.coding;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseListAlternative {
	public static void main(String[] args) {
		
		// reverse the list of number
		List<Integer> a = Arrays.asList(1, 2, 5, 6, 7, 8, 9, 10);
		List<Integer> reverseList = a.stream().collect(Collectors.toList());

	Collections.reverse(reverseList);
		System.out.println("Reverse List " + reverseList);
		
		

	}
}

// without stream api...

//import java.util.stream.Collectors;
//
//public class ReverseString {
//    public static void main(String[] args) {
//        String input = "Hello";
//
//        String reversed = new StringBuilder(input)
//                .reverse() // Reverse the string
//                .toString(); // Convert back to String
//        
//        System.out.println("Reversed String: " + reversed);
//    }
//}

// With Stream Api.......

//String string="Abhijeet";
//
//ArrayList<String> strings2=new ArrayList<>();
//strings2.add(string);
//
//strings2.stream().map(i->new StringBuffer(i).reverse()).forEach(i->System.out.println(i));



