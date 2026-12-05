class Practical29 {
    void method1() {
        int a = 10 / 0;
        System.out.println(a);
    }

    void method2() {
        method1();
    }

    void method3() {
        method2();
    }

    public static void main(String[] args) {
        Practical29 obj = new Practical29();

        try {
            obj.method3();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main method");
        }
    }
}