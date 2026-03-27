package com.cg.models;

	import org.springframework.data.annotation.Id;
	import org.springframework.data.mongodb.core.mapping.Document;

	import java.math.BigDecimal;
	import java.math.BigInteger;

	@Document(collection = "users") // Specify the MongoDB collection name
	public class Employee {

	    @Id
	    private int empId;
	    private String name;
	    private String departmentName;
	    private BigDecimal salary;
	    private BigInteger mobile;
	    private Address address;
	    
	    
	    
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}



		public Employee(int empId, String name, String departmentName, BigDecimal salary, BigInteger mobile,
				Address address) {
			super();
			this.empId = empId;
			this.name = name;
			this.departmentName = departmentName;
			this.salary = salary;
			this.mobile = mobile;
			this.address = address;
		}



		public int getEmpId() {
			return empId;
		}



		public void setEmpId(int empId) {
			this.empId = empId;
		}



		public String getName() {
			return name;
		}



		public void setName(String name) {
			this.name = name;
		}



		public String getDepartmentName() {
			return departmentName;
		}



		public void setDepartmentName(String departmentName) {
			this.departmentName = departmentName;
		}



		public BigDecimal getSalary() {
			return salary;
		}



		public void setSalary(BigDecimal salary) {
			this.salary = salary;
		}



		public BigInteger getMobile() {
			return mobile;
		}



		public void setMobile(BigInteger mobile) {
			this.mobile = mobile;
		}



		public Address getAddress() {
			return address;
		}



		public void setAddress(Address address) {
			this.address = address;
		} 
	    
	    

	}  