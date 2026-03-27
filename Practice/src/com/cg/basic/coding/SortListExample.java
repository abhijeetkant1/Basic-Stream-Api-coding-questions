package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortListExample 
{
public static void main(String[] args) {
	
//	List<Integer> numbers = Arrays.asList(20, 5, 10, 40, 15);
//
//    // Sorting in ascending order
//    List<Integer> sortedList = numbers.stream().sorted().collect(Collectors.toList());
//    System.out.println("Sorted in ascending order: " + sortedList);
//    
    
	String input = "shalini goyal";

    // Split the input, process it, and construct the output
    List<String> words = Arrays.stream(input.split(" "))
            .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase()) // Capitalize words
            .collect(Collectors.toList());

    // Manually rearrange the order for the output
    String output = words.get(1) + "," + words.get(0);

    // Print the output
    System.out.println(output);
}
}
