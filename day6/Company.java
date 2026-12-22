class Company {
	public static void main(String[] args) {

        String s1 = "Java";

        String s2 = "Java";

        String s3 = new String("Java");
		// string literals are stored in shared pool
        System.out.println(s1 == s2);
		// string s3 is stored in seperate heap ratheri.e new String creates seperate object on Heap
        System.out.println(s1 == s3);

        System.out.println(s1.equals(s3));
		//== checks the references whether they are same object or not
		// .equals checks the contents

    }
	
}

