package com.cg.basic.coding;

public class FunctionalInterfaceSum 
{
public static void main(String[] args) 
{

	SumInterface sum=(a,b)->a+b;
	
	int result=sum.add(15, 15);
	System.out.println("Sum of two integer: "+result);
}
}
@FunctionalInterface
interface SumInterface
{
	int add(int a, int b);
}