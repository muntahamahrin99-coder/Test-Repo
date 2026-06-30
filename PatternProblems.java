public class PatternProblems {

    // 1. Half Pyramid
    static void halfPyramid(int n) {// 5
        System.out.println("Half Pyramid:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 2. Inverted Half Pyramid
    static void invertedHalfPyramid(int n) {
        System.out.println("\nInverted Half Pyramid:");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 3. Full Pyramid
    static void fullPyramid(int n) {
        System.out.println("\nFull Pyramid:");
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 4. Number Pyramid
    static void numberPyramid(int n) {
        System.out.println("\nNumber Pyramid:");
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++)
                System.out.print(j + " ");

            System.out.println();
        }
    }

    // 5. Floyd's Triangle
    static void floydTriangle(int n) {
        System.out.println("\nFloyd's Triangle:");

        int num = 1;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }

            System.out.println();
        }
    }

    // 6. Butterfly Pattern
    static void butterfly(int n) {
        System.out.println("\nButterfly Pattern:");

        // Upper
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++)
                System.out.print("*");

            for (int j = 1; j <= 2 * (n - i); j++)
                System.out.print(" ");

            for (int j = 1; j <= i; j++)
                System.out.print("*");

            System.out.println();
        }

        // Lower
        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= i; j++)
                System.out.print("*");

            for (int j = 1; j <= 2 * (n - i); j++)
                System.out.print(" ");

            for (int j = 1; j <= i; j++)
                System.out.print("*");

            System.out.println();
        }
    }

    // 7. Hollow Square
    static void hollowSquare(int n) {
        System.out.println("\nHollow Square:");

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                if (i == 1 || i == n || j == 1 || j == n)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }

            System.out.println();
        }
    }

    // 8. Diamond Pattern
    static void diamond(int n) {
        System.out.println("\nDiamond Pattern:");

        // Upper Half
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= 2 * i - 1; j++)
                System.out.print("*");

            System.out.println();
        }

        // Lower Half
        for (int i = n - 1; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= 2 * i - 1; j++)
                System.out.print("*");

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int n = 5;
        halfPyramid(n);

        invertedHalfPyramid(n);
        fullPyramid(n);
        numberPyramid(n);
        floydTriangle(n);
        butterfly(4);
        hollowSquare(n);
        diamond(n);
    }
}