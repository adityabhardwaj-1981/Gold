// This program checks if a given number is a multiple of both 5 and 3 or not.
  
    import java.util.Scanner;

     public class Mom {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 5 == 0 && num % 3 == 0) {
            System.out.println("Multiple of both 5 and 3");
        } else {
            System.out.println("Not a multiple of both 5 and 3");
        }
    }
}

