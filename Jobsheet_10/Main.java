package Jobsheet_10;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(10);
        // Customer customer1 = new Customer("Nadia", "0812-0000-0001");
        // SavingsAccount acc1 = new SavingsAccount("A001", customer1, 100000, 0.01);
        // bank.addAccount(acc1);
        // Customer customer2 = new Customer("Sari", "0812-0000-0002");
        // CheckingAccount acc2 = new CheckingAccount("A002", customer2, 200000, 50000);
        // bank.addAccount(acc2);
        // Customer customer3 = new Customer("Rian", "0812-0000-0003");
        // SavingsAccount savings1 = new SavingsAccount("A003", customer3, 100000, 0.02);
        // bank.addAccount(savings1);
        // bank.processMonthEnd();
        try {
            Account foundAccount = bank.findAccount("A001");
            if (foundAccount != null) {
                System.out.println("Account found: " + foundAccount.getAccountNumber());
            } else {
                System.out.println("Account not found.");
            }
        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }


        // try {
        //     acc1.withdraw(70000);
        // } catch (InsufficientBalanceException e) {
        //     System.out.println(e.getMessage());
        // }

        // try {
        //     acc1.withdraw(30000);
        //     System.out.println("Withdrawal successful. New balance: " + acc1.getBalance());
        // } catch (InsufficientBalanceException e) {
        //     System.out.println(e.getMessage());
        // }

        // Customer customer1 = new Customer("Nadia", "0812-0000-0001");
        // SavingsAccount acc1 = new SavingsAccount("A001", customer1, 500000, 0.01);
        // acc1.withdraw(150000);

        // Customer customer2 = new Customer("Sari", "0812-0000-0002");
        // CheckingAccount acc2 = new CheckingAccount("A002", customer2, 200000, 50000);

        // Customer customer3 = new Customer("Rian", "0812-0000-0001");
        // SavingsAccount savings = new SavingsAccount("A003", customer3, 100000, 0.02);
        // savings.withdraw(70000);

        // Customer customer4 = new Customer("Dewi", "0812-0000-0002");
        // CheckingAccount checking = new CheckingAccount("A004", customer4, 100000, 200000);
        // checking.withdraw(250000);
        
        // Bank bank = new Bank(10);
        // bank.addAccount(acc1);
        // bank.addAccount(acc2);
        // bank.addAccount(savings);
        // bank.addAccount(checking);
        // bank.printAllAccounts();
        // bank.printMonthlyFee();

        // System.out.println("Before interest: " + savings.getBalance());
        // savings.applyInterest();
        // System.out.println("After interest: " + savings.getBalance());
    }
}