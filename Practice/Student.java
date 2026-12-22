class Student
{	
	String name;
	int marks;
	int rollNumber;
	static String schoolName = "DPS";
	
	void display(){
		System.out.println("Name: "+name);
		System.out.println("Marks: "+marks);
		System.out.println("RollNumber: "+rollNumber);
		System.out.println("School: "+schoolName);
	}
	public static void main(String [] args)
	{
		Student s1 = new Student();
		s1.name = "Aakash";
		s1.marks = 60;
		s1.rollNumber = 2; 
		
		s1.display();
		Student s2 = new Student();
		s2.name = "Bhupesh";
		s2.marks = 70;
		s2.rollNumber = 8; 
		
		s2.display();
	}
}