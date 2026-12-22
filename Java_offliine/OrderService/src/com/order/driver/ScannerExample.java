package com.order.driver;
import java.util.Scanner;
public class ScannerExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Name: ");
		String name = sc.next();
		System.out.println("Qualification: ");
		String qualification = sc.next();
		System.out.println("Percent: ");
		double percent = sc.nextDouble();
		System.out.println("Salary: ");
		while(!sc.hasNextInt()) {
			System.out.println("enter valid integer value");
			sc.next();
		}
		int salary = sc.nextInt();
		
		System.out.println("Name: "+name);
		System.out.println("Degree: "+qualification);
		System.out.println("Percent: "+percent);
		System.out.println("Salary: "+salary);
	
	}
}
