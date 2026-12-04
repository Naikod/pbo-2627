package Jobsheet_10;

public class Bank implements Auditable {
    private Account[] accounts;
    private int count;

    public Bank(int capacity) {
        accounts = new Account[capacity];
        count = 0;
    }

    public boolean addAccount(Account account) {
        if (count >= accounts.length) {
            return false;
        }
        accounts[count] = account;
        count++;
        return true;
    }

    public Account findAccount(String accountNumber) throws AccountNotFoundException {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        throw new AccountNotFoundException("Account not found: " + accountNumber);
    }

    public void printAllAccounts() {
        for (int i = 0; i < count; i++) {
            accounts[i].printInfo();
        }
    }

    public void printMonthlyFee(){
        for(int i = 0; i < count; i ++){
            System.out.println(accounts[i].getAccountNumber() + " fee: "+accounts[i].monthlyFee());
        }
    }

    public void processMonthEnd() {
        for (int i = 0; i < count; i++) {
            if (accounts[i] instanceof InterestBearing) {
                ((InterestBearing) accounts[i]).applyInterest();
                System.out.println(accounts[i].getAccountNumber() + " interest applied. New balance: " + accounts[i].getBalance());
            }
            System.out.println(accounts[i].getAccountNumber() + " monthly fee: " + accounts[i].monthlyFee());
        }
    }

    public String auditLog() {
        StringBuilder log = new StringBuilder();
        for (int i = 0; i < count; i++) {
            log.append(accounts[i].getAccountNumber())
               .append(" - ")
               .append(accounts[i].getOwner().getName())
               .append(" - balance: ")
               .append(accounts[i].getBalance())
               .append("\n");
        }
        return log.toString();
    }
}
