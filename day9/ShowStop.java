class ShowStop
{	static ShowStop st;
	public static void main(String args[])
	{
		st = new ShowStop();
		st.showInfo();
		//System.out.println(a);// compilation error cannot find symbol
	}
	private void showInfo(){
		int a = 100;//this value is local to this method i.e it cannot be accessed outside this method
		System.out.println("Welcome to park");
		System.out.println("Avoid littering");
		System.out.println("Do not pluck flowers");
		System.out.println(a);
	}
}