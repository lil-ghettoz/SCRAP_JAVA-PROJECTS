import java.util.Scanner;


public class Timer {
    public static void main(String[] args) throws InterruptedException{

        Scanner input = new Scanner(System.in);

         int hour, minute, second;

        while(true) {
            System.out.print("Enter Hour: ");
            hour = input.nextInt();
            System.out.print("Enter Minute: ");
            minute = input.nextInt();
            System.out.print("Enter Second: ");
            second = input.nextInt();

            if (hour < 0 || minute < 0 || second < 0 || minute > 59 || second > 59) {
                continue;
            }
            break;
        }

        while(hour > 0 || minute > 0 || second > 0) {
            clearScreen();
            System.out.printf("%02d:%02d:%02d", hour, minute, second);
            Thread.sleep(1000);

            if (second > 0) {
                second--;
            } else if (minute > 0) {
                second = 59;
                minute--;
            } else if (hour > 0) {
                minute = 59;
                second = 59;
                hour--;
            }
        }

        clearScreen();
        System.out.println("CountDown Is Finished!");

    }
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
