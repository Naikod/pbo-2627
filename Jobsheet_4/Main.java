package Jobsheet_4;

public class Main {
    public static void main(String[] args) {
        // Customer Nadia punya 2 rekening
        Customer customer1 = new Customer("Nadia", "0812-0000-0001");
        Account acc1 = new Account("A001", customer1, 500000);
        acc1.withdraw(150000); // saldo jadi 350000

        Account acc3 = new Account("A003", customer1, 1000000); // rekening kedua Nadia

        // Customer Sari punya 1 rekening
        Customer customer2 = new Customer("Sari", "0812-0000-0002");
        Account acc2 = new Account("A002", customer2, 200000);

        // Masukkan ke Bank
        Bank bank = new Bank(10);
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(acc3);

        System.out.println("=== Semua rekening ===");
        bank.printAllAccounts();

        System.out.println("\n=== Hasil findAccount(\"A002\") ===");
        Account found = bank.findAccount("A002");
        if (found != null) {
            found.printInfo();
        }

        // Tugas mandiri: cari semua rekening milik Nadia
        System.out.println("\n=== Hasil findAccountsByOwnerName(\"Nadia\") ===");
        Account[] nadiaAccounts = bank.findAccountsByOwnerName("Nadia");
        System.out.println("Jumlah rekening Nadia: " + nadiaAccounts.length);
        for (Account acc : nadiaAccounts) {
            acc.printInfo();
        }
    }
}