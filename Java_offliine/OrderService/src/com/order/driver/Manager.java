package com.order.driver;
import com.order.util.Employee;
public class Manager extends Employee {
	
	public Manager(String name) {
		super(name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager mg = new Manager("Ashok");
		mg.sayHello();
		
		Employee em = new Employee("Harsh");
		
	}

}
