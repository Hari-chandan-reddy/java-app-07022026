package com.codegnan.javaapp07022026.mathematics.twodshape;

import com.codegnan.javaapp07022026.mathematics.shapes.TwoDimensionalShapes;

public class Square extends TwoDimensionalShapes{
	int side;
	
	public Square(int side){
		this.side = side;
	}
	
	@Override
	public int calculateArea() {
		int area = side * side;
		
		return area;
	}
	
	@Override
	public int calculatePerimeter() {
		int perimeter = 4 * side;
		
		return perimeter;
	}
}