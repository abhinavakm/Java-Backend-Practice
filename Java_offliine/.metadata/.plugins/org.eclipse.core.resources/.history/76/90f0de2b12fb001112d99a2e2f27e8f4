package com.sample;

public class Prob {
	/*
	 * s1 and s2 are static members of Prob.All Student objects share the same amount.
	 * s1 and s2 are static references
	 */
	
	/**
	 * If we change from static to instance variable now each object gets its own copy of amount.
	 */
	static Student s1 = new Student();//s1 points to Student Object 
	static Student s2 = new Student();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Prob p1 =  new Prob();
		Prob p2 = new Prob();
		p1.s1.amount = 34;
		p1.s2.amount = 50;
		System.out.println(p1.s1.amount);//It accesses the static variable through a reference
		System.out.println(p1.s2.amount);
		System.out.println(p2.s2.amount);//It accesses the static variable through a reference
		System.out.println(p2.s1.amount);
		System.out.println(s1.amount);
		System.out.println(s2.amount);
		s1.fun();
	}

}
/**
 * Creating multiple objects does not create multiple copies of static variable
 */


//If the amount is STATIC than all the amount variables created would share the same value
/*If the amount is INSTANCE variable(without static) than the amount variables may have different values depending 
 * on the no of objects created and changed variable*/
