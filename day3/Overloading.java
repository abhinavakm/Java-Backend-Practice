class Overload{

    public static void main(String[] args) {

        System.out.println("Main with String array");

        main(100);
    }

    public static void main(int a) {

        System.out.println("Main with integer: " + a);
    }

    public static void main(String name) {

        System.out.println("Main with String: " + name);
    }
}