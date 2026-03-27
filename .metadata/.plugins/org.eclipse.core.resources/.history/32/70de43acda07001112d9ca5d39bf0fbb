package com.cg.basic.coding;


import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrimeCheckSimple {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Map<Boolean, List<Integer>> result = numbers.stream()
                .collect(Collectors.partitioningBy(PrimeCheckSimple::isPrime));

        System.out.println("Prime Numbers: " + result.get(true));
        System.out.println("Non-Prime Numbers: " + result.get(false));
    }

    // Very simple prime method
    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        return java.util.stream.IntStream.range(2, n)
                .noneMatch(i -> n % i == 0);
        
    }
}