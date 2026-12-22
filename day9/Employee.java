class Employee
{	int bonus = 10000;//Instance variable
	static String company = "TCS";// static variable
	public static void main(String [] args){
		int salary = 45000; // local variable
		Employee emp = new Employee();
		System.out.println("local variable value: "+salary);
		System.out.println("static variable value: "+company);
		System.out.println("instance variable value: "+emp.bonus);
	}
}