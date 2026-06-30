public class AllLoopsExample {

    public static void main(String[] args) {

        // ========================================
        // 1. FOR LOOP
        // ========================================
        System.out.println("=== FOR LOOP ===");

        for (int i = 0; i < 5; i++) {
            System.out.println("For Loop: " + i);
        }

        // ========================================
        // 2. WHILE LOOP
        // ========================================
        System.out.println("\n=== WHILE LOOP ===");

        int j = 1;

        while (j <= 5) {
            System.out.println("While Loop: " + j);
            j++;
        }

        // ========================================
        // 3. DO-WHILE LOOP
        // ========================================
        System.out.println("\n=== DO-WHILE LOOP ===");

        int k = 1;

        do {
            System.out.println("Do-While Loop: " + k);
            k++;
        } while (k <= 5);



              String a = "ABC";
        String b = "ABC";
        String c = new String("ABC");
        String d = new String("ABC");

        System.out.println(a==b);//true
        System.out.println(a==c);//false
        System.out.println(c==d);//false
        System.out.println(a.equals(c));//true
        System.out.println(c.equals(d));//true
        // ========================================
        // 4. FOR-EACH LOOP
        // ========================================
        System.out.println("\n=== FOR-EACH LOOP ===");

        String[] fruits = {
                "Apple",
                "Banana",
                "Orange",
                "Mango",
                "Pineapple"
        };
  
        for (String f : fruits) {
            switch (f) {
                case "Apple"-> System.out.println("Pineapple");
                case "Banana"-> System.out.println("Mango");
                case "Orange"-> System.out.println("Orange");
                default -> System.out.println("Fruits----");
            }
        }

        // ========================================
        // 5. NESTED LOOP
        // ========================================
        System.out.println("\n=== NESTED LOOP ===");

        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 4; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // ========================================
        // 6. BREAK STATEMENT
        // ========================================
        System.out.println("\n=== BREAK EXAMPLE ===");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Bangladesh" + i);

            if (i == 5) {
                continue;
            }
            System.out.println("Bangladesh" + i);
            System.out.println(i);
        }

        // ========================================
        // 7. CONTINUE STATEMENT
        // ========================================
        System.out.println("\n=== CONTINUE EXAMPLE ===");

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }

        // ========================================
        // 8. EVEN NUMBERS
        // ========================================
        System.out.println("\n=== EVEN NUMBERS ===");

        for (int i = 1; i <= 20; i++) {

            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        // ========================================
        // 9. SUM OF NUMBERS
        // ========================================
        System.out.println("\n\n=== SUM OF 1 TO 10 ===");

        int sum = 0;

        for (int i = 1; i <= 20; i++) {
            sum += i;
        }

        System.out.println("Sum = " + sum);

        // ========================================
        // 10. MULTIPLICATION TABLE
        // ========================================
        System.out.println("\n=== MULTIPLICATION TABLE OF 5 ===");

        int number = 5;

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}