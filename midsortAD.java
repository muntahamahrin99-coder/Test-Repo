import java.util.Arrays;

public class midsortAD{
    public static void main(String[] args) {

        // Array Sorting ascending or descending order.
        System.out.println("\n==========1. Array Sorting ascending or descending order==========");
        int[] arr = { 3, 5, 9, 7, 2, 1, 8, 4, 6 };

        // show un-sorted array.
        System.out.println("\nUnsorted Array: " + Arrays.toString(arr));

        // for (int i = 0; i < arr.length; i++) {
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[i] > arr[j]) {
        // int temp = arr[i];
        // arr[i] = arr[j];
        // arr[j] = temp;
        // }
        // }
        // }

        // System.out.println("\nAscending Order: ");
        // for (int i : arr){
        // System.out.print(i + " ");
        // }
        // // System.out.println("\nAscending Order: " + Arrays.toString(arr));

        // for (int i = 0; i < arr.length; i++) {
        // for (int j = i + 1; j < arr.length; j++) {
        // if (arr[i] < arr[j]) {
        // int temp = arr[i];
        // arr[i] = arr[j];
        // arr[j] = temp;
        // }
        // }
        // }

        // System.out.println("\nDescending Order: ");
        // for (int i : arr){
        // System.out.print(i + " ");
        // }
        // System.out.println("\nDescending Order: " + Arrays.toString(arr));

        sort(arr, true);
        System.out.println("\nAscending Order: ");
        printArray(arr);
        sort(arr, false);
        System.out.println("\nDescending Order: ");
        printArray(arr);
    }

    public static void sort(int[] arr, boolean isAscending) {
        if (isAscending)
            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] > arr[j]) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
        else
            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] < arr[j]) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
    }

    public static void printArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println("\n");
    }

}
