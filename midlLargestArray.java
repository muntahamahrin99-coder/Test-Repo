
import java.util.Arrays;
import java.util.Scanner;

public class midlLargestArray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String line = input.nextLine();
        String[] array = line.split(",");

        System.out.println("This array: " + Arrays.toString(array));

        int sum = 0;
        for ( String string : array){
            sum += Integer.parseInt(str.trim());
        }
    //     int max = Integer.parseInt(array[0].trim());
    //     int min = Integer.parseInt(array[0].trim());

    //     for (String str : array) {
    //         int val = Integer.parseInt(str.trim());

    //         if (val > max) {
    //             max = val;
    //         }

    //         if (val < min) {
    //             min = val;
    //         }
    //     }

    //     System.out.println("Maximum = " + max);
    //     System.out.println("Minimum = " + min);

    //     input.close();
    // }
}














// import java.util.Arrays;
// import java.util.Scanner;

// public class midlLargestArray {
//        public static void main(String[] args) {
//     // int[] numbers = { 25, 80, 15, 100, 45, 70};
//     // int max = numbers[0];
//     // // int min = numbers[0];
//     // for(int num: numbers){
//     //     if (num > max){
//     //         max = num;
//     //     }
//     //     // if (num < min){
//     //     //     min = num;
//     //     // }
//     // }
//     // System.out.println(max);
//     // // System.out.println(min);
//   Scanner input = new Scanner(System.in);
// String line = input.nextLine();
// String[] array = line.split(",");
// System.out.println("this array : " + Arrays.toString(array));
// int max = Integer.parseInt(array[0].trim());
// int min = Integer.parseInt(array[0].trim());
// for (String string : array){
//     int val = Integer.parseInt(string.trim());
//     if(val>max){
//         max = val;
//     }
//     if (val<min){
//         min = val;
//     }
// }
// System.out.println("\n" + max);



// }
// }
