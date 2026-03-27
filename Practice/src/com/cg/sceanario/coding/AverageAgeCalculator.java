package com.cg.sceanario.coding;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class AverageAgeCalculator 
{
public static void main(String[] args) {
	
	List<User> users=Arrays.asList(
			new User("Alice", 30, true),
			new User("Bob", 25, false),
			new User("Charliee", 35, true),
			new User("Rahul", 28, true)
			
			);
	
	OptionalDouble activeAge= AverageAgeCalculator(users);
	
	activeAge.ifPresentOrElse(
			avg -> System.out.println("Average age of active users: " + avg),
            () -> System.out.println("No active users found.")
            );
}
	

public static OptionalDouble AverageAgeCalculator(List<User> users)
{
	return users.stream().filter(User::isActive).mapToInt(User::getAge).average();
}

}

class User 
{
	private String name;
	private int age;
	private boolean isActive;
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String name, int age, boolean isActive) {
		super();
		this.name = name;
		this.age = age;
		this.isActive = isActive;
	}


	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}


	public boolean isActive() {
		return isActive;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", age=" + age + ", isActive=" + isActive + "]";
	}
	
	
	
}
