package com.codegnan.javaapp07022026.mathematics.shapes;


//using abstraction ---> force us to must use these methods in the child class.
public abstract class ThreeDimensionalShapes {
	public abstract double calculateCurvedSurfaceArea();
	public abstract double calculateTotalSurfaceArea();
	public abstract double calculateVolume();
}

/*
//Without using abstraction ---> allows us to use these methods(use @Override to have a check) and even if are not used there will be no problem. 
public class TwoDimensionalShapes {
	
	public int calculateArea() {
		return 0;
	}
	
	public int calculatePerimeter() {
		return 0;
	}
}
*/