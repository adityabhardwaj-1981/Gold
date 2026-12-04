//This program check 3 digit number code
      
import java.util.Scanner;

       public class Sc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n >= 100 && n <= 999) {
            System.out.println("Three digit number");
        } else {
            System.out.println("Not a three digit number");
        }

        sc.close();
    }
}

