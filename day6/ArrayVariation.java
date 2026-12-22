
class ArrayVariation {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30};
		//IndexOutOfBoundsException
        for (int i = 0; i <= arr.length; i++) {

            System.out.println(arr[i]);

        }

        System.out.println("Program completed");

    }
}
