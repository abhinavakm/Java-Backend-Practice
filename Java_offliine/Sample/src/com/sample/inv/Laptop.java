package com.sample.inv;

 class Asus {
	private int x =10;
	
	public void show() {
		System.out.println(x);
	}

}

class  Laptop extends Asus{
	
	public static void main(String[] args) {
		Laptop a = new Laptop();
		a.display();
	}
	
	public void display() {
		//System.out.println(x);// this will not work
		show();
		
	}
}
