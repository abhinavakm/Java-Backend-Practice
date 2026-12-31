package com.flow.src;

public class LoopWhile {
/**
 * WHILE LOOP
 * Execution: Condition → Body → Update → Condition.
 * @param args
 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 0;
		while (i < 5) // execute till the value is less than 5
		{
			System.out.println("value of i is " + i);
			i = i + 1;
		}
		
		//do while loop
		
		System.out.println("-------------------------=================-----------------");
		int j=0;
		do {
			System.out.println("executing");
			j=j+1;
		} while (j < 5);
	}

}
