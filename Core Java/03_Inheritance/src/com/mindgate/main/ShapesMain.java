package com.mindgate.main;

import com.mindgate.main.domain.Triangle;

public class ShapesMain {
	public static void main(String[] args) {
		//1. Create object of Triangle class
		Triangle triangle = new Triangle("Red", "Yellow");
		
		System.out.println();
		
		//2. Call draw() 
		triangle.draw();
		
		//3. Observe the program execution flow - Constructor Invocation
	}
}
