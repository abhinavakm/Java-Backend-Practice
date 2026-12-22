class Test {

    public static void main(String[] args) {

        //System.out.println(Employee.count); // ERROR private static is accessible within the same class
        System.out.println(Employee.salary);   // Works
        System.out.println(Employee.company);  // Works

        Employee.display(); // ERROR private static method is accessible within same class
    }
}