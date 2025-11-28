import java.util.Scanner;

public class SumAndAverageCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Sum And Average Calculator");
        System.out.println(" ");
        System.out.println("Enter Five NUMBER");
        System.out.println(" ");

        System.out.print("First NUMBER: ");
        float num1 = input.nextFloat();
        System.out.print("Second NUMBER: ");
        double num2 = input.nextDouble();
        System.out.print("Third NUMBER: ");
        double num3 = input.nextDouble();
        System.out.print("Fourth NUMBER: ");
        double num4 = input.nextDouble();
        System.out.print("Fifth NUMBER: ");
        double num5 = input.nextDouble();

        double finalnum = num1 + num2 + num3 + num4 + num5;

        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");

        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println("Number 3: " + num3);
        System.out.println("Number 4: " + num4);
        System.out.println("Number 5: " + num5);
        
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");

        System.out.println("The Sum of five numbers is " + (finalnum));
        System.out.println("The Average of five numbers is " + (finalnum / 5));

        System.out.println(" ");
        System.out.println(" ");

    }

}
