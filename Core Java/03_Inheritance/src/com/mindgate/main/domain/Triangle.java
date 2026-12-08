package com.mindgate.main.domain;

public class Triangle extends Shapes {
	
	private String outlineColor;
	
	public Triangle() {
		System.out.println("Triangle object created");
		System.out.println("Default constructor of Triangle");
	}
	
	public Triangle(String color,String outlineColor) {
		super(color);
		this.outlineColor = outlineColor;
		System.out.println("Triangle object created");
		System.out.println("Overloaded constructor of Triangle");
	}
	
	
	@Override
	public void draw() {
		super.draw();
		System.out.println("Drawing triangle with outline : " + outlineColor);
		
	}
}
