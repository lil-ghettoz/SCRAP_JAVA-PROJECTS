import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private Double balance;

    public BankAccount(String name) {
        this.accountHolder = name;
        this.balance = 0.0;
    
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrawn; $" + amount);
        } else {
            System.out.println("Invalid or Insufficient Funds");
        }
    }    

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}


public class simpleBank {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Name To Create Account: ");
        String name = input.nextLine();

        BankAccount account = new BankAccount(name);
        int choices;

        do {
            System.out.println("\nWelcome, " + account.getAccountHolder() + "!");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("Choose an Option: ");
            choices = input.nextInt();

            switch (choices) {
                case 1:
                    System.out.print("Enter A Amount To Deposit: ");
                    double dep = input.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter A Amount To Withdraw: ");
                    double wid = input.nextDouble();
                    account.withdraw(wid);
                    break;
                case 3:
                    account.checkBalance();
                    break;     
                case 4:
                    System.out.println("Thank You For Using The Simple Bank!");
                default:
                    System.out.println("Invalid Choice.");    

            }
            
        } while (choices != 4);

        input.close();
    }
}
