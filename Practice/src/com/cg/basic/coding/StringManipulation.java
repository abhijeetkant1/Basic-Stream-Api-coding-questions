package com.cg.basic.coding;

public class StringManipulation 
{
//without Streams Api..
	public static void main(String[] args) {
		
		String input="Capgemini";
		
		String modifiedString=input.replace("C", "@");
		System.out.println(modifiedString);
		
		String reversedString=new StringBuilder(modifiedString).reverse().toString();
		
		System.out.println("Reversed Strings = "+reversedString);
		
	}
}
