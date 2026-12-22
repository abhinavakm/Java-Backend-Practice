class HomeWork2
{
	public static void main(String [] args)
	{
		System.out.println("This will print");
		
	}
	//Calling the method outside will throw compile error
	DayWork.show();
	
}

class DayWork2 
{
  public static void show()
  {
	System.out.println("You are lucky");
  }

}