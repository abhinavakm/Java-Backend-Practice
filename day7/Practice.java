class Practice {
    public static void main(String[] args) {
        byte a = 10;
		
		//here compilation error happen as byte cannot be converted to int explicitly
        a += 20;
        System.out.println(a);

        a = a + 20;
        System.out.println(a);
    }
}