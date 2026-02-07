package com.codegnan.javaapp07022026.program;

import com.codegnan.javaapp07022026.mathematics.twodshape.Rectangle;
import com.codegnan.javaapp07022026.mathematics.twodshape.Square;
import com.codegnan.javaapp07022026.mathematics.threedshapes.Hemisphere;
import com.codegnan.javaapp07022026.mathematics.threedshapes.Cylinder;

public class MainProgram {
	public static void main(String[] args) {
		
		Rectangle rectangle = new Rectangle(6,3);
		System.out.println("Area of Rectangle: " + rectangle.calculateArea());
		System.out.println("Perimeter of Rectangle:" + rectangle.calculatePerimeter());
		
		System.out.println();
		
		Square square= new Square(5);
		System.out.println("Area of Square: " + square.calculateArea());
		System.out.println("Perimeter of Square: " + square.calculatePerimeter());
		
		System.out.println();
		
		Hemisphere hemisphere = new Hemisphere(7);
		System.out.println("Curved Surface Area of Hemisphere: " + hemisphere.calculateCurvedSurfaceArea());
		System.out.println("Total Surface Area of Hemisphere: " + hemisphere.calculateTotalSurfaceArea());
		System.out.println("Volume of Hemisphere: " + hemisphere.calculateVolume());

		System.out.println();
		
		Cylinder cylinder = new Cylinder(7, 12);
		System.out.println("Curved Surface Area of Cylinder: " + cylinder.calculateCurvedSurfaceArea());
		System.out.println("Total Surface Area of Cylinder: " + cylinder.calculateTotalSurfaceArea());
		System.out.println("Volume of Cylinder: " + cylinder.calculateVolume());	

		System.out.println();		
	}
}