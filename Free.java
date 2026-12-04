// This program checks if a given number is a multiple of 5 or not.


import java.util.Scanner;

public class Free {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 5 == 0) {
            System.out.println(num + " is a multiple of 5");
        } else {
            System.out.println(num + " is not a multiple of 5");
        }
    }
}