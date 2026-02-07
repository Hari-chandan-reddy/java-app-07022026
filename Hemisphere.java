package com.codegnan.javaapp07022026.mathematics.threedshapes;

import com.codegnan.javaapp07022026.mathematics.shapes.ThreeDimensionalShapes;

public class Hemisphere extends ThreeDimensionalShapes {
	int radius;
	double PI = 3.14159;
	
	public Hemisphere(int radius){
		this.radius = radius;
	}
	
	
	//Curved Surface Area = 2πr²
	@Override
	public double calculateCurvedSurfaceArea() {
		double curvedSurfaceArea = 2 * PI * radius * radius;
		
		return curvedSurfaceArea;
	}
	
	//Total Surface Area = 3πr²
	@Override
	public double calculateTotalSurfaceArea() {
		double totalSurfaceArea = 3 * PI * radius * radius * radius;
		
		return totalSurfaceArea; 
	}
	
	//Volume = (2/3)πr³
	@Override
	public double calculateVolume() {
		double volume = (2.0/3.0) * PI * radius * radius * radius;
		
		return volume;
	}
}