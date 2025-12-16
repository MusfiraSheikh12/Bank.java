public class Bank {

    public double balance;

    public Bank(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public void withdraw(double amount) {
        if (amount < balance) {
            balance = balance - amount;
        }
    }

    public void printBalance() {
        System.out.println("Balance is: " + balance);
    }

    public static void main(String[] args) {
        Bank account = new Bank(500);
        account.deposit(-100);
        account.withdraw(600);
        account.printBalance();
    }
}