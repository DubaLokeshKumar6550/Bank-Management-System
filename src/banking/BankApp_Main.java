package banking;

import java.util.Scanner;

public class BankApp_Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankServices service = new BankServices();

        while (true) {

            System.out.println("\n--- Bank Management Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    Account acc = new Account(0, name, email, balance);
                    service.createAccount(acc);
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    service.deposit(id, amount);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int wid = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double wamount = sc.nextDouble();

                    service.withdraw(wid, wamount);
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int cid = sc.nextInt();

                    service.checkBalance(cid);
                    break;

                case 5:
                    System.out.println("Exiting Bank Management System. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 5.");
            }
        }
    }
}