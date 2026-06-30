public class AscDesc2dClass7 {
    public static void main(String[] args) {

        // 2d Array Sorting ascending or descending order.
        System.out.println("\n==========2d Array Sorting ascending or descending order==========");
        int[][] arr = {
            { 2, 1, 3 },
            { 5, 6, 4 },
            { 9, 7, 8 }
        };


        // show un-sorted array.
        // System.out.println("\nUnsorted Array: ");
        // for (int[] arr1 : arr) {
        //     for (int j = 0; j < arr1.length; j++) {
        //         System.out.print(arr1[j] + " ");
        //     }
        //     System.out.println();
        // }

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                for (int k = j + 1; k < arr1.length; k++) {
                    if (arr1[j] > arr1[k]) {
                        int temp = arr1[j];
                        arr1[j] = arr1[k];
                        arr1[k] = temp;
                    }
                }
            }
        }
        System.out.println("\nAscending Order: ");

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + " ");
            }
            System.out.println();
        }

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                for (int k = j + 1; k < arr1.length; k++) {
                    if (arr1[j] < arr1[k]) {
                        int temp = arr1[j];
                        arr1[j] = arr1[k];
                        arr1[k] = temp;
                    }
                }
            }
        }
        System.out.println("\nDescending Order: ");

        for (int[] arr1 : arr) {
            for (int j = 0; j < arr1.length; j++) {
                System.out.print(arr1[j] + " ");
            }
            System.out.println();
        }
    }
}

















//  import java.util.Arrays;
// import java.util.Collection;
// import java.util.Scanner;

// public class midTwoDArraySort {
//     public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter array size: ");
        // int n = sc.nextInt();
        // int[] arr = new int[n];
        // System.out.println();


        // Arrays.sort(arr);
        // System.out.println("Ascending order:" + Arrays.toString(arr));
        // Arrays.sort(arr, Collection.reverseOrder());
        // System.out.println("Descending order: " + + Arrays.toString(arr));


       



        // Scanner sc = new Scanner(System.in);

        // System.out.print("Enter array size: ");
        // int n = sc.nextInt();

        // int[] arr = new int[n];

        // System.out.println("Enter array elements:");
        // for (int i = 0; i < n; i++) {
        //     arr[i] = sc.nextInt();
        // }

        // // Ascending Sorting
        // for (int i = 0; i < n - 1; i++) {
        //     for (int j = i + 1; j < n; j++) {
        //         if (arr[i] > arr[j]) {
        //             int temp = arr[i];
        //             arr[i] = arr[j];
        //             arr[j] = temp;
        //         }
        //     }
        // }

        // System.out.println("Array in Ascending Order:");
        // for (int i = 0; i < n; i++) {
        //     System.out.print(arr[i] + " ");
        // }

