package Jobsheet_10;

public class CheckingAccount extends Account implements Auditable {
    private double overdraftLimit;
    public static final double MONTHLY_FEE = 15000;

    @Override 
    public double monthlyFee(){
        return MONTHLY_FEE;
    }

    public CheckingAccount(String accountNumber, Customer owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }


    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override 
    protected boolean canWithdraw(double amount) {
        return amount > 0 && amount <= getBalance() + overdraftLimit;
    }

    @Override 
    public void printInfo(){
        super.printInfo();
        System.out.println("Account type: Checking, overdraft limit: " + overdraftLimit);
    }

    @Override 
    public String auditLog(){
        return super.getAccountNumber() + " Balance: "+super.getBalance();
    }
}