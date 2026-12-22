class Park
{
	static Park pk;
	public static void main(String args[])
	{
		System.out.println("default value: "+pk);
		pk = new Park();
		pk.showInfo();
		
	}
	
	private void showInfo(){
		System.out.println("Welcome to park");
		System.out.println("Avoid littering");
		System.out.println("Do not pluck flowers");
	}
}