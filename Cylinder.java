package com.codegnan.javaapp07022026.mathematics.threedshapes;

import com.codegnan.javaapp07022026.mathematics.shapes.ThreeDimensionalShapes;

public class Cylinder extends ThreeDimensionalShapes {
	int radius;
	int height;
	double PI = 3.14159;
	
	public Cylinder(int radius, int height){
		this.radius = radius;
		this.height = height;
	}
	
	
	//Curved Surface Area = 2πrh
	@Override
	public double calculateCurvedSurfaceArea() {
		double curvedSurfaceArea = 2 * PI * radius * height;
		
		return curvedSurfaceArea;
	}
	
	//Total Surface Area = 2πr(r + h)
	@Override
	public double calculateTotalSurfaceArea() {
		double totalSurfaceArea = 2 * PI * radius * (radius + height);
		
		return totalSurfaceArea; 
	}
	
	//Volume = πr²h
	@Override
	public double calculateVolume() {
		double volume = PI * radius * radius * height;
		
		return volume;
	}
}