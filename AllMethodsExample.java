public class AllMethodsExample {

    // ==========================================
    // 1. Method Without Parameters & Without Return
    // ==========================================
    public static void displayMessage() {
        System.out.println("Welcome to Java!");
    }

    // ==========================================
    // 2. Method With Parameters & Without Return
    // ==========================================
    public static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    // ==========================================
    // 3. Method Without Parameters & With Return
    // ==========================================
    public static int getNumber() {
        return 100;
    }

    // ==========================================
    // 4. Method With Parameters & With Return
    // ==========================================
    public static int add(int a, int b) {
        return a + b;
    }

    // ==========================================
    // 5. Method Overloading
    // ==========================================
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    // ==========================================
    // 6. Recursive Method
    // ==========================================
    public static int factorial(int n) {

        if (n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // ==========================================
    // 7. Varargs Method
    // ==========================================
    public static int sum(int... numbers) {

        int total = 0;

        for (int num : numbers) {
            total += num;
        }

        return total;
    }

    // ==========================================
    // 8. Instance Method (Non-Static)
    // ==========================================
    public void showInstanceMethod() {
        System.out.println("This is an instance method");
    }

    // ==========================================
    // 9. Static Method
    // ==========================================
    public static void showStaticMethod() {
        System.out.println("This is a static method");
    }

    // ==========================================
    // 10. Main Method
    // ==========================================
    public static void main(String[] args) {

        System.out.println("===== 1. No Parameter, No Return =====");
        displayMessage();

        System.out.println("\n===== 2. Parameter, No Return =====");
        greet("Saiful");

        System.out.println("\n===== 3. No Parameter, Return =====");
        int number = getNumber();
        System.out.println(number);

        System.out.println("\n===== 4. Parameter, Return =====");
        int result = add(10, 20);
        System.out.println(result);

        System.out.println("\n===== 5. Method Overloading =====");
        System.out.println(multiply(5, 4));
        System.out.println(multiply(2.5, 3.5));

        System.out.println("\n===== 6. Recursive Method =====");
        System.out.println("Factorial of 5 = "
                + factorial(5));

        System.out.println("\n===== 7. Varargs Method =====");
        System.out.println(sum(10, 20, 30));
        System.out.println(sum(1, 2, 3, 4, 5));

        System.out.println("\n===== 8. Instance Method =====");

        AllMethodsExample obj =
                new AllMethodsExample();

        obj.showInstanceMethod();

        System.out.println("\n===== 9. Static Method =====");
        showStaticMethod();
    }
}