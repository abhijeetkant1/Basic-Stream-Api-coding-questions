package com.cg.basic.coding;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class StringFrequency 
{
public static void main(String[] args) 
{
	
	String s = "this is Mahesh this is Mahesh";
	 
	ArrayList<String> list = new ArrayList<>();

	String[] sn = s.split(" ");

	for (String str : sn) {

		list.add(str);

	}

	Map<String, Long> n = list.stream().filter(c->c!="").collect(Collectors.groupingBy(i -> i, Collectors.counting()));

	System.out.println(n);
}
}
