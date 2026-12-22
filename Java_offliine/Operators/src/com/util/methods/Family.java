package com.util.methods;

class Parents{
	public static int getMembers() {
		int count = 7;
		return count;
	}
}
/**\
 * Static method in parent + static method in child with the same signature = Method Hiding.
 */
public class Family extends Parents {
	public static int getMembers() {
		int count = 4;
		return count;
	}
	
	public static void main(String[] args) {
		Family f = new Family();	
		System.out.println(f.getMembers());
		Parents p = new Parents();
		System.out.println(p.getMembers());
		Parents p2 = new Family();//invokes the parent's static method.
		
		System.out.println(p2.getMembers());
	}
}
