class CompoundAssign
{
	public static void main(String args[])
	{
		float a = 5.5f;
		a += 6.5;
		System.out.println(a);// this will produce double value
		//a= a+6.5; this will throw compilation error as this performs narrowing conversion
	}
}