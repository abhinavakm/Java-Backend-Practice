class Similar {
    int x = 10;
    static int x = 20;
// two variables with same name within same class cannot happen
    public static void main(String[] args) {
        Similar d = new Similar();
        System.out.println(d.x);
        System.out.println(Demo.x);
    }
}