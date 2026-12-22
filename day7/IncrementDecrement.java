class IncrementDecrement
{
	public static void main(String args[])
	{
		int a = 7;
		// a++ ->7 -> after increment is 8 -> than after ++a is 9 (7+9 =16)
		System.out.println(a++ + ++a);
		System.out.println("Value of a after first print "+a);
		// a++ ->9 -> after increment is 10 -> than after ++a is 11 (9-11 =-2)
		System.out.println(a++ - ++a);
		System.out.println("Value of a after second print "+a);
		// a-- ->11 -> after decrement is 10 -> than after --a is 9 (11+9 =20)
		System.out.println(a-- + --a);
		System.out.println("Value of a after third print "+a);
		// a-- ->9 -> after decrement is 8 -> than after --a is 7 (9-7 =2)
		System.out.println(a-- - --a);
		System.out.println("Value of a after fourth print "+a);
	}
}