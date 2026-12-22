
class ArrayReference {
    public static void main(String[] args) {

        int arr1[] = {10, 20, 30};

		//here array is not copied instead the reference is copied so that both variables point to same object in memory.
        int arr2[] = arr1;
		
		//to get copy of arr1 we can use clone method
		//arr[2] =arr1.clone();

        arr2[1] = 200;

        System.out.println(arr1[1]);
        System.out.println(arr2[1]);

        arr2 = new int[]{40, 50, 60};

        System.out.println(arr1[1]);
        System.out.println(arr2[1]);

    }
}
