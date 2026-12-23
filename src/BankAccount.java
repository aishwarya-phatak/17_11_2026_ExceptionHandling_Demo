public class BankAccount {
    private int bankAccountNumber;
    private String bankAccountName;
    private String branchName;
    private double balance;

    public BankAccount() {
        this.bankAccountNumber = 12531;
        this.bankAccountName = "Omkar";
        this.branchName = "Deccan";
        this.balance = 100000.00;
    }

    public BankAccount(int bankAccountNUmber, String bankAccountName, String branchName, int balance) {
        this.bankAccountNumber = bankAccountNUmber;
        this.bankAccountName = bankAccountName;
        this.branchName = branchName;
        this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
        IO.println("\nYour Current Balance is : " + balance);
    }

//    public void withdraw(double amount) throws Exception{
//        if (amount > balance){
//            throw new ArithmeticException("Please enter the amount less than balance in your account");
//        }
//        balance -= amount;
//        IO.println("\n Your balance after withdrawal is : " + balance);
//    }

    public void withdraw(double amount){
        if (amount > balance){
            throw new ArithmeticException("Please enter the amount less than balance in your account");
        }
        balance -= amount;
        IO.println("\n Your balance after withdrawal is : " + balance);
    }
}
