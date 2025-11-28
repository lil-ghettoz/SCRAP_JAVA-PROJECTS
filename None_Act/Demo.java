import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        

        System.out.println(" ");

        System.out.println("Enter A Number To Print A Multiplication Table");
        System.out.print("Type Here: ");
        int number = input.nextInt();

        System.out.println(" ");
        
        System.out.println("The Multiplication Table Of " + number + ":");

        System.out.println(" ");
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        
        System.out.println(" ");
        System.out.println(" ");












































        // System.out.print("What is Your Name? ");
        // String name = input.nextLine();
        // System.out.println("Your Name IS " + name);
        // System.out.println("The Length of the your Name: " + name +  " is  " + name.length());
        // System.out.println("This is The UpperCase: " + name.toUpperCase());
        // System.out.println("This Is The LowerCase: " + name.toLowerCase());

        // System.out.print("Guess A Number From 1 To 5: ");
        // int random_num = (int)(Math.random() * 6);
        // int guess_num = input.nextInt();
         


        // if (random_num == guess_num) {
        //     System.out.println("The Random Number is " + random_num);
        //     System.out.println("Your Guess Number Is " + guess_num);
        //     System.out.println("You Guess It Right");
        // } else if (random_num != guess_num) {
        //     System.out.println("The Random Number is " + random_num);
        //     System.out.println("Your Guess Number Is " + guess_num);
        //     System.out.println("Wrong! Try Again!");
        // } else if (guess_num < 6) {
        //     System.out.println("Invalid Guess Please Try Again!");
        // }













      
    }
     
}
