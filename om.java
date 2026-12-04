// This program checks if a given number is a multiple of 5, 3, and 7.

import java.util.Scanner;

public class om {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 5 == 0 && num % 3 == 0 && num % 7 == 0) {
            System.out.println("Multiple of 5, 3 and 7");
        } else {
            System.out.println("Not a multiple of 5, 3 and 7");
        }
    }
}
