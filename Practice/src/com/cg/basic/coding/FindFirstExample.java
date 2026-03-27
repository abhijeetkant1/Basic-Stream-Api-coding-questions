package com.cg.basic.coding;

import java.util.Arrays;
import java.util.*;

public class FindFirstExample {
	public static void main(String[] args) {

		List<Integer> m1 = Arrays.asList(100, 99, 88, 77);
	Optional<Integer> firstElement=m1.stream().findFirst();
	System.out.println(firstElement);

		Optional<Integer> min = m1.stream().min(Integer::compareTo);

//Integer::compareTo is used to compare integers
		System.out.println(min);
	}
}
