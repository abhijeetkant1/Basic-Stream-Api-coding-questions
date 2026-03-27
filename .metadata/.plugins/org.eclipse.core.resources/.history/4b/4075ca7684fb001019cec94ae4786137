package com.cg.basic.coding;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class FindAverage 
{
public static void main(String[] args) {
	
	List<Integer> list=Arrays.asList(1,2,3,5,7,85,67);
	
	OptionalDouble average=list.stream().mapToInt(Integer::intValue).average();
	
	average.ifPresent(avg-> System.out.println("Average : " +avg));
}
}
