package com.codegnan.javaapp07022026.mathematics.twodshape;

import com.codegnan.javaapp07022026.mathematics.shapes.TwoDimensionalShapes;

public class Rectangle extends TwoDimensionalShapes{
	int length;
	int width;
	
	public Rectangle(int length, int width){
		this.length = length;
		this.width = width;
	}
	
	@Override
	public int calculateArea() {
		int area = length * width;
		
		return area;
	}
	
	@Override
	public int calculatePerimeter() {
		int perimeter = 2 * (length + width);
		
		return perimeter;
	}
}