package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ConcatenateStringLists 
{
public static void main(String[] args) {
	
	List<String> list1=Arrays.asList("Apple", "Banana", "Cherry");
    List<String> list2=Arrays.asList("Date", "Elderberry", "Fig");
    
    List<String> concatenatedList=Stream.concat(list1.stream(),list2.stream()).collect(Collectors.toList());
    System.out.println(concatenatedList);
    
}
}
