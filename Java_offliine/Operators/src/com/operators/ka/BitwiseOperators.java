package com.operators.ka;

public class BitwiseOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 5;//0101
		int b = 6;//0110
		
		System.out.println(a&b);
		System.out.println(a|b);
		System.out.println(a^b);
		System.out.println(~a);
		
		System.out.println(a<<1);//shifting left equivalent to multiplying by 2
		System.out.println(b>>1);//shifting right equivalent to dividing by 2
		
		System.out.println("Current value:"+a);
		System.out.println(a>>>1); //unsigned right shift
	}

}
/*
 * Real-time use cases:
- Low-level networking.
- Binary protocol parsing.
- Bit flags and permissions.
- Performance-sensitive bit manipulation.
 */
