package com.cg.basic.coding;



 public interface LengthOfString
{

abstract boolean sum(String a,int i);

public static void main(String[] args) 
{
//List<String> list=Arrays.asList("Abhi","Abhijeet","Abhijit");
	
LengthOfString e =(a,i)-> a.length()<i ? true : false ;

System.out.println("String length smaller than integer :" +e.sum("Abh", 4) );
	
}
}


/*
 Create Lamda expression

Takes 2 args

One is string and another is integer

Get the length of the string 

compare with integer

if length of string is smaller than integer return true else return false
 */
