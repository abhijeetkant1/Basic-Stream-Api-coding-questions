package com.cg.sceanario.coding;

interface Calculator {
    int add(int a, int b);
}

class SimpleCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new SimpleCalculator();
        System.out.println("Sum: " + calc.add(5, 3)); 
    }
}

