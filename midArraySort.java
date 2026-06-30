// import java.util.Arrays;

public class midArraySort {

    public static void main(String[] args) {
        
     int[] arr = { 4, 6, 2, 9, 5};

//         for ( int i = 0; i < arr1.length; i++){
//             for (int j = i + 1; j <arr1.length; j++){
//                 if (arr1[i] > arr1[j]){
//                     int temp = arr1 [i];
//                     arr1 [i] = arr1 [j];
//                     arr1 [j] = temp;
//                 }
//             }
//         }
  
//     for ( int i: arr1){
//         System.out.println(i + " ");

//     }    
// System.out.println(" \n");





//         for ( int i = 0; i < arr2.length; i++){
//             for (int j = i + 1; j <arr2.length; j++){
//                 if (arr2[i] < arr2[j]){
//                     int temp = arr2 [i];
//                     arr2 [i] = arr2 [j];
//                     arr2 [j] = temp;
//                 }
//             }
//         }
  
//     for ( int i: arr2){
//         System.out.println(i + " ");

//     }    


System.out.println(" \n");


// int[][] arr2D = {
//     {5, 2, 8, 1},
//     {9, 3, 6, 4 },
//     {7, 8, 2, 5},
// };
//  for (int[] is : arr2D){
//     Arrays.sort(is);
//  }

// int[][] arr2D = {
//     {5, 2, 8, 1},
//     {9, 3, 6, 4 },
//     {7, 8, 2, 5},
// };
// for (int[] iS : arr2D){
//     for ( int i = 0; i < arr.length; i++){
//             for (int j = i + 1; j <arr.length; j++){
//                 if (arr[i] > arr[j]){
//                     int temp = arr [i];
//                     arr [i] = arr [j];
//                     arr [j] = temp;
//                 }
//             }
//         }
// } 

// for (int[] iS: arr2D){
//     printArray(iS);

// }

int[][] arr2D = {
            {10, 35, 20, 40},
            {48, 28, 54, 63, 32, 18},
            {22, 42},
        };

        for (int[] is : arr2D) {
             for (int i = 0; i < is.length; i++){
                for (int j = i + 1; j < is.length; j++){
                    if (is[i] > is[j]){
                        int temp = is[i];
                        is[i] = is[j];
                        is[j] = temp;
                    }
                }
            }
        }

        for (int[] is : arr2D) {
            printArray(is);
        }





sort(arr, true);
System.out.println(" Ascending Order");
printArray(arr);

sort(arr,  false);
System.out.println(" Descending Order");
printArray(arr);



}


public static void sort( int[] arr, boolean isAscending){
    if (isAscending == true){
        for ( int i = 0; i < arr.length; i++){
            for (int j = i + 1; j <arr.length; j++){
                if (arr[i] > arr[j]){
                    int temp = arr [i];
                    arr [i] = arr [j];
                    arr [j] = temp;
                }
            }
        }
    } else {
         for ( int i = 0; i < arr.length; i++){
            for (int j = i + 1; j <arr.length; j++){
                if (arr[i] < arr[j]){
                    int temp = arr [i];
                    arr [i] = arr [j];
                    arr [j] = temp;
                }
            }
        }
    }

    
}
 public static void printArray(int[] arr){
    for (int i : arr){
        System.out.print(i + " ");
    }
    System.out.println("\n");
 }

}


