package com.sample.inv;

import com.sample.SeniorClass;
public class JuniorClass extends SeniorClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JuniorClass jc = new JuniorClass();
		jc.display();
		
		SeniorClass sc = new SeniorClass();
		//System.out.println(sc.number); this will give error as senior class is not visible
	}
	
	public void display() {
		System.out.println("value: "+number);
	}

}
