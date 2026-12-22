
class StringVariation {
    public static void main(String[] args) {

        String str = "Programming";

        System.out.println(str.length());

        System.out.println(str.charAt(0));

        System.out.println(str.charAt(10));
		
		
	// StringIndexOutOfBoundsException
        System.out.println(str.charAt(11));

        System.out.println("Execution completed");

    }
}
