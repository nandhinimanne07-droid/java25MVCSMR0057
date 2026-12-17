package lapprogram.Bankaccount03;

class BankAccount {
    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class BankAccountEx {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        //SETTING Valid balance
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getBalance());
        //Trying to set negative balnce
        b1.setBalance(-2000);
        System.out.println("Balance:" + b1.getBalance());
        //balance should  remains unchanged
        System.out.println ("Balance:" + b1.getBalance());
        //Direct access is not allowed
        //b1.balance
    }
}

