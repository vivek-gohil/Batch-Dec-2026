package com.mindgate.main.domain;

public class Shapes {
	
	private String color;
	
	public Shapes() {
		System.out.println("Shapes object created");
		System.out.println("Default constructor of Shapes");
	}
	
	public Shapes(String color) {
		System.out.println("Shapes object created");
		System.out.println("Overloaded constructor of Shapes");
		this.color = color; 
	}
	
	public void draw() {
		System.out.println("Drawing shapes!!");
		if(color != null) {
			System.out.println("Drawing Shape Color :: " +color);
		}
	}
}
