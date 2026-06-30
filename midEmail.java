import java.util.Scanner;

public class midEmail {
    public static void problem(){
          Scanner sc = new Scanner(System.in);
    System.out.print("enter email: ");
    String email = sc.nextLine();
    if (email.contains("@") && email.contains(".")){
        System.out.println("Valid Email");
    }else{
        System.out.println("Invalid Email");
    }

    }
}
