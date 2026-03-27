package com.cg.basic.coding;

import java.util.Arrays;

public class SortArray 
{
public static void main(String[] args) {
	
	int arr [] = {1,12,4,5,7};
	Arrays.sort(arr);
	
	Arrays.stream(arr).forEach(System.out::println);
}
}
