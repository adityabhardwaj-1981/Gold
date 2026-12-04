
  // This code check  3 digit number and multiple of  2 , 5 and 10


    import java.util.Scanner;

           public class Yt {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n >= 100 && n <= 999 && n % 10 == 0) {
            System.out.println("Three digit number and multiple of 10");
        } else {
            System.out.println("Not a three digit number or not a multiple of 10");
        }

        sc.close();
    }
}

  

