// This program checks if a given number is a two-digit number.

    import java.util.Scanner;

public class Qc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n >= 10 && n <= 99) {
            System.out.println("Two digit number");
        } else {
            System.out.println("Not a two digit number");
        }

        sc.close();
    }
}

