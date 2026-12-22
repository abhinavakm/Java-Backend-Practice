package com.util.methods;

public class Area {
	
	public int calculateArea(int length, int width) {
		int area = length*width;
		return area;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Area a = new Area();
		System.out.println("Area in square cm "+a.calculateArea(20, 50));
	}

}
 