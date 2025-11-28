import java.io.*;
import java.util.*;

public class Banking_System {

    public static final String FILE_NAME = "accounts.txt";
    public static final String TRANSACTION_FILE = "transactions.txt";
    public static final String DELIMITER = ",";

    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int choices;

        do {
            System.out.println("\n$Banking System$");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choices = input.nextInt();
            input.nextLine();

            switch (choices) {
                case 1: createAccount(input); break;
                case 2: deposit(input); break;
                case 3: withdraw(input); break;
                case 4: checkBalance(input); break;
                case 5: viewTransactionHistory(); break;
                case 6: System.out.println("Thank You for using the Banking System!"); break;
                default: System.out.println("Invalid Choice! Please try again.");
            }
        } while (choices != 6);

        input.close();
    }

    public static void createAccount(Scanner input) throws IOException {
        System.out.print("Enter Account Number: ");
        String accNumber = input.nextLine();
        System.out.print("Enter Your Name: ");
        String accName = input.nextLine();
        System.out.print("Enter Initial Deposit: ");
        double accBalance = input.nextDouble();
        input.nextLine();

        if (accBalance < 0) {
            System.out.println("Initial deposit cannot be negative!");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(accNumber + DELIMITER + accName + DELIMITER + accBalance);
            writer.newLine();
        }

        logTransaction(accNumber, "Account Created", accBalance);
        System.out.println("Account Created Successfully!");
    }

    public static void deposit(Scanner input) throws IOException {
        System.out.print("Enter Account Number: ");
        String accNumber = input.nextLine();
        System.out.print("Enter Amount to Deposit: ");
        double amount = input.nextDouble();
        input.nextLine();

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }

        List<String> lines = readFile();
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(DELIMITER);
            if (parts[0].equals(accNumber)) {
                double accBalance = Double.parseDouble(parts[2]) + amount;
                lines.set(i, parts[0] + DELIMITER + parts[1] + DELIMITER + accBalance);
                found = true;
                break;
            }
        }

        if (found) {
            writeFile(lines);
            logTransaction(accNumber, "Deposit", amount);
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public static void withdraw(Scanner input) throws IOException {
        System.out.print("Enter Account Number: ");
        String accNumber = input.nextLine();
        System.out.print("Enter Amount to Withdraw: ");
        double amount = input.nextDouble();
        input.nextLine();

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }

        List<String> lines = readFile();
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(DELIMITER);
            if (parts[0].equals(accNumber)) {
                double accBalance = Double.parseDouble(parts[2]);
                if (amount > accBalance) {
                    System.out.println("Insufficient Balance!");
                    return;
                }
                accBalance -= amount;
                lines.set(i, parts[0] + DELIMITER + parts[1] + DELIMITER + accBalance);
                found = true;
                break;
            }
        }

        if (found) {
            writeFile(lines);
            logTransaction(accNumber, "Withdrawal", amount);
            System.out.println("Amount Withdrawn Successfully!");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public static void checkBalance(Scanner input) throws IOException {
        System.out.print("Enter Account Number: ");
        String accNumber = input.nextLine();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                if (parts[0].equals(accNumber)) {
                    System.out.println("Account Holder: " + parts[1]);
                    System.out.println("Balance: " + parts[2]);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Account Not Found!");
            }
        }
    }

    public static void viewTransactionHistory() throws IOException {
        System.out.println("\nTransaction History:");
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTION_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No transaction history found.");
        }
    }

    private static void logTransaction(String accNumber, String type, double amount) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {
            String timestamp = new Date().toString();
            writer.write(accNumber + DELIMITER + type + DELIMITER + amount + DELIMITER + timestamp);
            writer.newLine();
        }
    }

    private static List<String> readFile() throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    private static void writeFile(List<String> lines) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}