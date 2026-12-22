class HomeWork
{
	public static void main(String [] args)
	{
		System.out.println("This will print");
		// method of another class should be called inside the main method
		DayWork.show();
	}
	
}

class DayWork 
{
  public static void show()
  {
	System.out.println("You are lucky");
  }

}