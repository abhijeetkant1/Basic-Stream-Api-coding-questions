package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountStringLength 
{

	public static void main(String[] args) {
		
		List<String> strings=Arrays.asList("hello", "world", "java", "stream","api");
		
		Map<Integer, List<String>> stringLength=strings.stream().sorted()
				.collect(Collectors.groupingBy(String::length));
		
		System.out.println("String length : "+stringLength);
	
}
}

/*  sortedStringsDesc
List<String> sortedStringsDesc = strings.stream()
.sorted((s1, s2) -> Integer.compare(s2.length(), s1.length())) // Reverse order
.collect(Collectors.toList());

System.out.println(sortedStringsDesc);


 
List<String>  ss  =strings.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList());
System.out.println(ss);

//}
//}
//*/