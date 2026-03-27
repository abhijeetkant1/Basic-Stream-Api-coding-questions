package com.cg.sceanario.coding;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MostExpensiveProduct 
{

	public static void main(String[] args) {
		
		List<Product> products=new ArrayList<>();
		products.add(new Product("Laptop",15000.0));
		products.add(new Product("Mobile",25000.0));
		products.add(new Product("Tablet",15000.0));
		products.add(new Product("Monitor",15000.0));
		
		
		Optional<Product> mostExpensiveProduct = findMostExpensiveProduct(products);
		
		 if (mostExpensiveProduct.isPresent()) {
	            System.out.println("The most expensive product is: " + mostExpensiveProduct.get());
	        } else {
	            System.out.println("The product list is empty.");
	        }
	}
public static Optional<Product> findMostExpensiveProduct(List<Product> products)
{
	return products.stream().max(Comparator.comparingDouble(Product::getPrice));
}
}
class Product
{
	private String name;
	private double price;
	
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(String name, double price) {
		super();
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
	}
	
	
}