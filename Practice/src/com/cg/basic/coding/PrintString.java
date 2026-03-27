package com.cg.basic.coding;

public class PrintString 
{

//without stream api
	public static void main(String[] args) {
		
		String str="@Abhijeet@";
		for(int i=0;i<str.length();i++)
		{
		System.out.print(str.charAt(i));	
		}
	}
}

/*with stream api

String str="@Abhi@";
Arrays.stream(str.split("")).forEach(System.out::print());
*/
