import java.util.Scanner;

public class Looping_Asterisk_Pattern {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.println(" \"Looping Asterisk Pattern\" ");
        System.out.println(" ");
        System.out.println(" ");

        System.out.print("Enter A Symbol Here: ");
        char symbol = input.next().charAt(0);
        System.out.print("Enter A Number For Rows (Prob 1): ");
        int row1 = input.nextInt();

        System.out.println(" ");
        System.out.println("Problem 1: Right-Angled Triangle");
        for (int i = 0; i < row1; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        System.out.println(" ");
        System.out.print("Enter A Number For Rows (Prob 2): ");
        int row2 = input.nextInt();

        System.out.println(" ");
        System.out.println("Problem 2: Inverted Pyramid");
        for (int i = 0; i <= row2-1; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= row2-1-i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        System.out.println(" ");
        System.out.print("Enter A Number Here (Odd Number Only)(Prob 3): ");
        int row3 = input.nextInt();

        System.out.println(" ");
        if (row3 % 2 == 0) {
            System.out.println("Invalid! Please try again");
        } else {
            System.out.println("Problem 3: Diamond Pattern");

        for (int i = 0; i <= row3; i++) {

            for (int j = 0; j < row3-i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
        for (int i = 0; i <= row2-1; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= row2-1-i; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
     
    }


        System.out.println(" ");
        System.out.println(" ");
         
    }
} 


