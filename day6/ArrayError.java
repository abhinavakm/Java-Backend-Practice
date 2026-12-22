
class ArrayError {
    public static void main(String[] args) {

        int arr1[] = new int[5];
		//missing size in arr2
        int arr2[] = new int[];

        int arr3[] = {10, 20, 30};
		
		//array initializer used outside a declaration Above we have size of 5 but here the size is 3
        arr1 = {40, 50, 60};
		//incompatible types
        arr3[1] = "Java";

        System.out.println(arr3[1]);

    }
}
