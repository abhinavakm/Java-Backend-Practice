class Scope {
    void display() {
        System.out.println("Instance method");
    }
	//A static method cannot directly invoke an instance method without an object.It will give "Compilation error"
    static void show() {
        display();
    }

    public static void main(String[] args) {
        show();
    }
}