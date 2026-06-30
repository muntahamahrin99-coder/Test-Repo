public class MathCharacterDemo {


    public static int  factorial(int n){
    if ( n == 1){
        return 1;
    }
    return n * factorial (n-1);
}
    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // max()
        System.out.println("Max = " + Math.max(a, b));

        // min()
        System.out.println("Min = " + Math.min(a, b));

        // pow()
        System.out.println("Power (2^5) = " + Math.pow(2, 5));

        // sqrt()
        System.out.println("Square Root of 64 = " + Math.sqrt(64));

        // abs()
        System.out.println("Absolute Value of -25 = " + Math.abs(-25));

        // ceil()
        System.out.println("Ceil of 5.2 = " + Math.ceil(5.2));

        // floor()
        System.out.println("Floor of 5.8 = " + Math.floor(5.8));

        // round()
        System.out.println("Round of 5.6 = " + Math.round(5.6));

        // random()
        System.out.println("Random Number = " + Math.random());

        // random 1-100
        int randomNum = (int) (Math.random() * 100) + 1;
        System.out.println("Random Number (1-100) = " + randomNum);

        // Math.E
        System.out.println("Value of E = " + Math.E);

        // Math.PI
        System.out.println("Value of PI = " + Math.PI);

        // sin()
        System.out.println("Sin(30°) = "
                + Math.sin(Math.toRadians(30)));

        // cos()
        System.out.println("Cos(60°) = "
                + Math.cos(Math.toRadians(60)));

        // tan()
        System.out.println("Tan(45°) = "
                + Math.tan(Math.toRadians(45)));

        char ch1 = 'A';
        char ch2 = 'a';
        char ch3 = '5';
        char ch4 = ' ';

        System.out.println("isLetter(A): " +
                Character.isLetter(ch1));

        System.out.println("isDigit(5): " +
                Character.isDigit(ch3));

        System.out.println("isLetterOrDigit(A): " +
                Character.isLetterOrDigit(ch1));

        System.out.println("isUpperCase(A): " +
                Character.isUpperCase(ch1));

        System.out.println("isLowerCase(a): " +
                Character.isLowerCase(ch2));

        System.out.println("toUpperCase(a): " +
                Character.toUpperCase(ch2));

        System.out.println("toLowerCase(A): " +
                Character.toLowerCase(ch1));

        System.out.println("isWhitespace(' '): " +
                Character.isWhitespace(ch4));

        System.out.println("getNumericValue('5'): " +
                Character.getNumericValue(ch3));
        
                

System.out.println("factorial:" + factorial(34));


 
    }
}
// int a =10;
// int b = 3;
// System.out.println("Max: " + Math.max(a, b));
