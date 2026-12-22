class Information
{
	public static void main(String args[])
	{
		String s1 = "hello";
		String s2 = s1;
		System.out.println(s2);
		
		//here string s2 is reassigned
		//here object is not modified instead it is pointing to a new object i.e s2 pointed to different object
		s2 = "python";
		System.out.println(s1);
        System.out.println(s2);
	}
}