package com.sample;

public class NonPrimitive {
	String name;
	Integer marks;
	int[] numbers;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NonPrimitive np = new NonPrimitive();
		System.out.println(np.name);
		System.out.println(np.marks);
		System.out.println(np.numbers);
		
		Sample sp = new Sample();
		System.out.println(sp.age);
	}

}
/*
 * Here both class and variable have default access - same package
 */
class Sample{
	int age;//instance variable 
}
