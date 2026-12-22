class TypeCast
{
	public static void main(String args[])
	{
		//double to int
		double d = 789.00;
		//long to short
		long l = 12356096L;
		//char to int
		char ch = 'Y';
		char qu = 'A';
		//float to long
		float v = 23.55f;
		
		System.out.println((int)(d));
		System.out.println((short)(l));
		System.out.println((int)(ch));
		System.out.println((long)(v));

		
		// both the char are converted to int value
		System.out.println((ch+qu));
		
		
	}
}