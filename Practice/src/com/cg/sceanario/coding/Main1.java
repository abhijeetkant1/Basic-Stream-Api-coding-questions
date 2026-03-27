package com.cg.sceanario.coding;
 

@FunctionalInterface
interface Adder {
    int add(int a, int b);
}



public class Main1 {
    public static void main(String[] args) {
      
        Adder addition = (a, b) -> a + b;

     
        System.out.println("Sum: " + addition.add(5, 3));
    }
}
