class PracticeTest {
    public static void main(String[] args) {
        short a = 1000;
        byte b = 20;
        char c = 'B';
		
		//here all the values treated as int implicit typecasting
        int result = (a + b) * c;

        System.out.println(result);
    }
}