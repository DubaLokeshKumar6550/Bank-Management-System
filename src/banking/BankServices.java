package banking;

public class BankServices {

    private final AccountRepository ar = new AccountRepository();

    public void createAccount(Account acc) {
        if (acc != null) {
            ar.createAccount(acc);
        }
    }

    public void deposit(int id, double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        Account acc = ar.getAccount(id);

        if (acc != null) {
            double newBalance = acc.getBalance() + amount;
            ar.updateBalance(id, newBalance);
            System.out.println("Deposit Successful. New Balance: " + newBalance);
        } else {
            System.out.println("Account not found with ID: " + id);
        }
    }

    public void withdraw(int id, double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        Account acc = ar.getAccount(id);

        if (acc != null) {
            if (acc.getBalance() >= amount) {
                double newBalance = acc.getBalance() - amount;
                ar.updateBalance(id, newBalance);
                System.out.println("Withdrawal Successful. Remaining Balance: " + newBalance);
            } else {
                System.out.println("Insufficient Balance! Current Balance: " + acc.getBalance());
            }
        } else {
            System.out.println("Account not found with ID: " + id);
        }
    }

    public void checkBalance(int id) {
        Account acc = ar.getAccount(id);

        if (acc != null) {
            System.out.println("Account ID: " + acc.getId() + " | Name: " + acc.getName() + " | Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found with ID: " + id);
        }
    }
}