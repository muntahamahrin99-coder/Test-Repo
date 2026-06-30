import java.util.Arrays;
import java.util.Collections;

public class AllArraysExample {

    public static void main(String[] args) {
        arrayD();
        // ==========================================
        // 1. DECLARE AND INITIALIZE ARRAY
        // ==========================================
        int[] numbers = { 10, 20, 30, 40, 50 };

        System.out.println("=== Original Array ===");
        System.out.println(Arrays.toString(numbers));

        // ==========================================
        // 2. ACCESS ARRAY ELEMENT
        // ==========================================
        System.out.println("\n=== Access Element ===");
        System.out.println("First Element : " + numbers[0]);
        System.out.println("Last Element  : " + numbers[numbers.length - 1]);

        // ==========================================
        // 3. UPDATE ARRAY ELEMENT
        // ==========================================
        numbers[2] = 300;

        System.out.println("\n=== Update Element ===");
        System.out.println(Arrays.toString(numbers));

        // ==========================================
        // 4. ARRAY LENGTH
        // ==========================================
        System.out.println("\n=== Array Length ===");
        System.out.println(numbers.length);

        // ==========================================
        // 5. FOR LOOP
        // ==========================================
        System.out.println("\n=== For Loop ===");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // ==========================================
        // 6. FOR-EACH LOOP
        // ==========================================
        System.out.println("\n=== For Each Loop ===");

        for (int num : numbers) {
            System.out.println(num);
        }

        // ==========================================
        // 7. SUM OF ARRAY
        // ==========================================
        int sum = 0;

        for (int num : numbers) {
            sum += num;
        }

        System.out.println("\nSum = " + sum);

        // ==========================================
        // 8. FIND MAXIMUM
        // ==========================================
        int max = numbers[0];

        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Maximum = " + max);

        // ==========================================
        // 9. FIND MINIMUM
        // ==========================================
        int min = numbers[0];

        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }

        System.out.println("Minimum = " + min);

        // ==========================================
        // 10. SORT ARRAY
        // ==========================================

        Integer[] sortArray = { 40, 10, 70, 20, 30, 10, 100, 11 }; // 10, 20, 30, 40, 70

        Arrays.sort(sortArray);

        System.out.println("\n=== Sorted Array ===");
        System.out.println(Arrays.toString(sortArray));

        Integer[] arr = { 5, 2, 9, 1, 3 };
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));

        // 40, 10, 70, 20, 30
        // sorts index 1 to 3 only
        Arrays.sort(arr, 1, 4);

        // 4. Sort with custom comparator
        String[] names = { "Ali", "Sadia", "Mohammad", "Rakib", "Kamal", "Mamun" };
        Arrays.sort(names, (a, b) -> a.length() - b.length());
        System.out.println("\nSort with custom comparator" + Arrays.toString(names));

        // Arrays.sort(names, (a, b) -> a.compareTo(b));
        // System.out.println("\nSort with custom comparator 2
        // "+Arrays.toString(names));

        // use multiple threads.
        Arrays.parallelSort(arr);

        int[] arrN = { 5, 2, 9, 1, 3 };

        for (int i = 0; i < arrN.length; i++) {
            for (int j = 0; j < arrN.length - 1; j++) {
                if (arrN[j] > arrN[j + 1]) {
                    int temp = arrN[j];
                    arrN[j] = arrN[j + 1];
                    arrN[j + 1] = temp;
                }
            }
        }

        for (int num : arrN) {
            System.out.print(num + " ");
        }

        // for (int i = 0; i < arr.length - 1; i++) {
        // int minIndex = i;

        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[j] < arr[minIndex]) {
        // minIndex = j;
        // }
        // }

        // int temp = arr[i];
        // arr[i] = arr[minIndex];
        // arr[minIndex] = temp;
        // }

        // for (int num : arr) {
        // System.out.print(num + " ");
        // }

        // ==========================================
        // 11. BINARY SEARCH
        // ==========================================
        int position = Arrays.binarySearch(sortArray, 30);

        System.out.println("\nPosition of 30 = " + position);

        // ==========================================
        // 12. COPY ARRAY
        // ==========================================

        String a = "Hello World!";
        String b = a;
        a = "Hello Bangladesh!";

        int x = 50;
        int y = x;
        x = 60;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int[] abc = { 5, 2, 7, 9, 3, 4, 6 };
        int[] lmn = Arrays.copyOf(abc, abc.length);

        abc[0] = 100;
        lmn[1] = 200;

        System.out.println("abc = " + Arrays.toString(abc));
        System.out.println("lmn = " + Arrays.toString(lmn));

        int[] copiedArray = Arrays.copyOf(numbers, numbers.length);

        System.out.println("\n=== Copied Array ===");
        System.out.println(Arrays.toString(copiedArray));

        // ==========================================
        // 13. COMPARE ARRAYS
        // ==========================================
        int[] arr1 = { 1, 2, 3 };
        int[] arr2 = { 1, 3, 2 };

        System.out.println("\n=== Compare Arrays ===");
        System.out.println(Arrays.equals(arr1, arr2));

        // ==========================================
        // 14. FILL ARRAY
        // ==========================================
        int[] marks = new int[5];

        Arrays.fill(marks, 100);

        System.out.println("\n=== Fill Array ===");
        System.out.println(Arrays.toString(marks));

        // ==========================================
        // 15. REVERSE ARRAY
        // ==========================================
        int[] reverseArray = { 5, 6, 7, 1, 5, 3, 4 };
        int[] ra = new int[reverseArray.length];
        System.out.println("\n=== Reverse Array ===");

        // for (int i = reverseArray.length - 1; i >= 0; i--) {
        // ra[reverseArray.length - 1 - i] = reverseArray[i];
        // }

        for (int i = 0; i < reverseArray.length / 2; i++) {
            int temp = reverseArray[i];
            reverseArray[i] = reverseArray[reverseArray.length - 1 - i];
            reverseArray[reverseArray.length - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(reverseArray));

        System.out.println();

        // ==========================================
        // 16. STRING ARRAY
        // ==========================================
        // String[] names = {
        // "Saiful",
        // "Rahim",
        // "Karim"
        // };

        System.out.println("\n=== String Array ===");

        for (String name : names) {
            System.out.println(name);
        }

        // ==========================================
        // 17. MULTI-DIMENSIONAL ARRAY
        // ==========================================
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6, 7 },
                { 7, 8, 9 },
                { 10, 11, 12 }
        };

        System.out.println("\n=== 2D Array ===");

        for (int[] ar : matrix) {
            for (int val : ar) {
                System.out.print (val + " ");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(matrix));



        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }


        // ==========================================
        // 18. JAGGED ARRAY
        // ==========================================
        int[][] jagged = {
                { 1, 2 },
                { 3, 4, 5 },
                { 6, 7, 8, 9 }
        };

        System.out.println("\n=== Jagged Array ===");

        for (int[] row : jagged) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        // ==========================================
        // 19. ARRAY OF OBJECTS
        // ==========================================
        String[] courses = new String[3];

        courses[0] = "Java";
        courses[1] = "Spring";
        courses[2] = "Angular";

        System.out.println("\n=== Array of Objects ===");

        for (String course : courses) {
            System.out.println(course);
        }

        System.out.println(Arrays.toString(new int[] { 11, 22, 33, 44 }));

        // ==========================================
        // 20. ANONYMOUS ARRAY
        // ==========================================
        System.out.println("\n=== Anonymous Array ===");

        printArray(new int[] { 11, 22, 33, 44 });

    }

    public static void arrayD() {
        // =====================================================
        // 1. ARRAY DECLARATION
        // =====================================================

        // Only declaration (no memory allocated yet)
        int[] numbers1;

        // Another valid syntax (less commonly used)
        int numbers2[];

        // =====================================================
        // 2. ARRAY CREATION
        // =====================================================

        // Create an integer array with size 5
        int[] marks = new int[5];

        // Default values for int array = 0
        System.out.println("Default first value: " + marks[2]);

        // =====================================================
        // 3. ASSIGN VALUES
        // =====================================================

        marks[0] = 80;
        marks[1] = 85;
        marks[2] = 90;
        marks[3] = 75;
        marks[4] = 95;

        System.out.println(Arrays.toString(marks));

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Index " + i + " = " + marks[i]);
        }

        for (int i : marks) {
            System.out.println(i);
        }

        System.out.println("\nAssigned Values:");
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // =====================================================
        // 4. DECLARE AND INITIALIZE TOGETHER
        // =====================================================

        int[] scores = { 10, 20, 30, 40, 50 };

        System.out.println("\nScores Array:");
        System.out.println(scores[0]);
        System.out.println(scores[1]);
        System.out.println(scores[2]);

        // =====================================================
        // 5. ACCESS ARRAY ELEMENTS
        // =====================================================

        System.out.println("\nAccessing Elements:");
        System.out.println("First Score : " + scores[0]);
        System.out.println("Last Score  : " + scores[4]);

        // =====================================================
        // 6. UPDATE ARRAY ELEMENTS
        // =====================================================

        scores[1] = 99;

        System.out.println("\nAfter Update:");
        System.out.println(scores[1]);

        // =====================================================
        // 7. ARRAY LENGTH
        // =====================================================

        System.out.println("\nArray Length:");
        System.out.println(scores.length);

        // =====================================================
        // 8. LOOP USING FOR
        // =====================================================

        System.out.println("\nUsing Traditional For Loop:");

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index " + i + " = " + scores[i]);
        }

        // =====================================================
        // 9. LOOP USING FOR-EACH
        // =====================================================

        System.out.println("\nUsing For-Each Loop:");

        for (int score : scores) {
            System.out.println(score);
        }

        // =====================================================
        // 10. STRING ARRAY
        // =====================================================

        String[] names = {
                "Saiful",
                "John",
                "Alice",
                "David"
        };

        System.out.println("\nString Array:");

        for (String name : names) {
            System.out.println(name);
        }

        // =====================================================
        // 11. SUM OF ARRAY ELEMENTS
        // =====================================================

        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        System.out.println("\nTotal Sum: " + sum);

        // =====================================================
        // 12. FIND MAXIMUM VALUE
        // =====================================================

        // 10,50,40,20,5,9,100

        int max = scores[0];
        int min = scores[0];

        // for (int score : scores) {
        // if (score > max) {
        // max = score;
        // }
        // if (score < min) {
        // min = score;
        // }
        // }
        for (int i = 0; i < names.length; i++) {

            int score = scores[i];

            if (score > max) {
                max = score;
            }
            if (score < min) {
                min = score;
            }
        }

        System.out.println("Maximum Value: " + max);
        System.out.println("Minimum Value: " + min);

        // int max = Arrays.stream(scores).max().getAsInt();
        // int min = Arrays.stream(scores).min().getAsInt();

        // =====================================================
        // 13. MULTI-DIMENSIONAL ARRAY (2D ARRAY)
        // =====================================================

        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        System.out.println("\n2D Array:");

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                System.out.print(matrix[row][col] + " ");
            }

            System.out.println();
        }

        // =====================================================
        // 14. DEFAULT VALUES OF ARRAYS
        // =====================================================

        int[] intArray = new int[3];
        double[] doubleArray = new double[3];
        boolean[] boolArray = new boolean[3];
        String[] stringArray = new String[3];

        System.out.println("\nDefault Values:");

        System.out.println("int      = " + intArray[0]); // 0
        System.out.println("double   = " + doubleArray[0]); // 0.0
        System.out.println("boolean  = " + boolArray[0]); // false
        System.out.println("String   = " + stringArray[0]); // null

        // =====================================================
        // 15. ARRAY INDEX OUT OF BOUNDS EXAMPLE
        // =====================================================

        System.out.println("\nImportant Note:");
        System.out.println(
                "Valid indexes for scores array: 0 to "
                        + (scores.length - 1));

        // Uncommenting below line will cause runtime error
        // System.out.println(scores[10]);

        // Error:
        // ArrayIndexOutOfBoundsException

        // =====================================================
        // 16. ARRAY REFERENCE DEMONSTRATION
        // =====================================================

        int[] a = { 1, 2, 3 };

        // b references the same array object
        int[] b = a;

        b[0] = 100;

        System.out.println("\nArray Reference Example:");
        System.out.println(a[0]); // 100
        System.out.println(b[0]); // 100

        // Both variables point to the same array object.

        // =====================================================
        // SUMMARY
        // =====================================================

        System.out.println("\n=== ARRAY SUMMARY ===");
        System.out.println("1. Stores multiple values.");
        System.out.println("2. Same data type only.");
        System.out.println("3. Index starts from 0.");
        System.out.println("4. Fixed size.");
        System.out.println("5. Use length to get size.");
        System.out.println("6. Use loops to process elements.");
        System.out.println("7. Arrays are objects in Java.");
    }

    public static void printArray(int[] arr) {

        for (int value : arr) {
            System.out.println(value);
        }
    }

    public static void arrayFunctionExample() {

        int[] arr = { 50, 10, 30, 20, 40 };

        // =====================================
        // toString()
        // =====================================
        System.out.println(Arrays.toString(arr));

        // =====================================
        // sort()
        // =====================================
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        // =====================================
        // binarySearch()
        // Array must be sorted
        // =====================================
        int index = Arrays.binarySearch(arr, 30);
        System.out.println("Index = " + index);

        // =====================================
        // copyOf()
        // =====================================
        int[] copy = Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.toString(copy));

        // =====================================
        // copyOfRange()
        // =====================================
        int[] range = Arrays.copyOfRange(arr, 1, 4);
        System.out.println(Arrays.toString(range));

        // =====================================
        // equals()
        // =====================================
        int[] a1 = { 1, 2, 3 };
        int[] a2 = { 1, 2, 3 };

        System.out.println(Arrays.equals(a1, a2));

        // =====================================
        // fill()
        // =====================================
        Arrays.fill(a1, 100);
        System.out.println(Arrays.toString(a1));

        // =====================================
        // compare() (Java 9+)
        // =====================================
        int result = Arrays.compare(a1, a2);
        System.out.println(result);

        // =====================================
        // mismatch() (Java 9+)
        // =====================================
        int mis = Arrays.mismatch(a1, a2);
        System.out.println(mis);

        // =====================================
        // deepToString()
        // =====================================
        int[][] matrix = {
                { 1, 2 },
                { 3, 4 }
        };

        System.out.println(Arrays.deepToString(matrix));

        // =====================================
        // deepEquals()
        // =====================================
        int[][] m1 = { { 1, 2 }, { 3, 4 } };
        int[][] m2 = { { 1, 2 }, { 3, 4 } };

        System.out.println(Arrays.deepEquals(m1, m2));

        // =====================================
        // parallelSort()
        // Large Arrays
        // =====================================
        int[] nums = { 9, 5, 7, 2, 1 };

        Arrays.parallelSort(nums);

        System.out.println(Arrays.toString(nums));

        // =====================================
        // setAll()
        // =====================================
        int[] values = new int[5];

        Arrays.setAll(values, i -> i * 10);

        System.out.println(Arrays.toString(values));

        // =====================================
        // parallelPrefix()
        // =====================================
        int[] prefix = { 1, 2, 3, 4 };

        Arrays.parallelPrefix(prefix, Integer::sum);

        System.out.println(Arrays.toString(prefix));

        // =====================================
        // stream()
        // =====================================
        int total = Arrays.stream(arr).sum();

        System.out.println("Sum = " + total);
    }
}