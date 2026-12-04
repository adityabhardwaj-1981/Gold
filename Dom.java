// This program checks if a given number is a multiple of 10 or not.


    import java.util.Scanner;
      public class Dom {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 10 == 0) {
            System.out.println("Multiple of 10");
        } else {
            System.out.println("Not a multiple of 10");
        }
    }
}

