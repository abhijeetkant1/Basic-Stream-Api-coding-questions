package com.cg.models;

	import org.springframework.data.annotation.Id;
	import org.springframework.data.mongodb.core.mapping.Document;

	import java.util.List;

	@Document(collection = "departments") // MongoDB collection name
	public class Department {

	    @Id
	    private int id; // Department ID
	    private String name; // Department name
	    private List<Employee> employees; // List of employees in the department

	    // Getters and Setters
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public List<Employee> getEmployees() {
	        return employees;
	    }

	    public void setEmployees(List<Employee> employees) {
	        this.employees = employees;
	    }
	}

