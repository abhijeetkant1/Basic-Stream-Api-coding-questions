package com.cg.basic.coding;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElements 
{
public static void main(String[] args) 
{
	List<Integer> l1=Arrays.asList(1,2,3,5,6,7,2,3,5,7,8);
	
	Set<Integer> seen=new HashSet<>();
	
//	The ! is used to identify duplicates
	List<Integer> duplicate=l1.stream().filter(i-> !seen.add(i)).collect(Collectors.toList());
// If seen.add(i) returns false (i.e., the element is already present),!seen.add(i) becomes true, indicating the element is a duplicate.
	System.out.println("Duplicate Elements= "+duplicate);
		
}
}