import java.util.Scanner;

public class Class_Sched {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.println(" ");

        System.out.println("       \"Class Schedule\"  ");
        System.out.println(" ");
        System.out.println("       Monday    = \"mon\" ");
        System.out.println("       Tuesday   = \"tue\" ");
        System.out.println("       Wednesday = \"wed\" ");
        System.out.println("       Thursday =  \"thur\" ");
        System.out.println("       Friday   =  \"fri\" ");
        System.out.println("       Saturday =  \"sat\" ");
        System.out.println("       Sunday   =  \"sun\" ");
        System.out.println(" ");

        System.out.print("Select A Day That You Want To Know: ");
        String answer = input.nextLine();

        System.out.println(" ");

        switch (answer) {

            case "mon":
            System.out.println("   Ethics                  |  7:30 AM - 9:00 AM  ");
            System.out.println("   Art Appreciation        |  9:00 AM - 10:30 AM  ");
            System.out.println("   Calculus                |  10:30 AM - 12:00 PM  ");
            System.out.println("   Discrete Mathematics    |  1:00 PM - 2:30 Pm  ");
            System.out.println("   Computer Programming 2  |  2:30 PM - 4:00 PM  ");
            break;

            case "tue":
            System.out.println("   STS        |  9:00 AM - 10:30 AM");
            System.out.println("   PATHFIT 2  |  1:00 PM - 3:00 PM");
            break;

            case "wed":
            System.out.println("   Euthenics 2             |  2:00 PM - 3:00 PM");
            System.out.println("   Computer Programming 2  |  5:00 PM - 7:00 PM (VR201)");
            break;

            case "thur":
            System.out.println("   Ethics                  |  7:30 AM - 9:00 AM  ");
            System.out.println("   Art Appreciation        |  9:00 AM - 10:30 AM  ");
            System.out.println("   Calculus                |  10:30 AM - 12:00 PM  ");
            System.out.println("   Discrete Mathematics    |  1:00 PM - 2:30 Pm  ");
            System.out.println("   Computer Programming 2  |  2:30 PM - 4:00 PM  ");
            break;

            case "fri":
            System.out.println("   STS  |  9:00 AM - 10:30 AM");
            break;

            case "sat":
            System.out.println("   NO CLASS ON THIS DAY");
            break;

            case "sun":
            System.out.println("   NSTP 2  |  7:30 AM - 12:00 PM");
            break;

            default:
            System.out.println("   Invalid Selection! Please Try Again.");

                           
        }
        

        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
    }        
}
 