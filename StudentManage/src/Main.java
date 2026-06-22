public class Main {
    public static void main(String[] args) {

        class BankAccount {

            private String accountHolder;
            private double balance;

            BankAccount(String accountHolder, double balance) {
                this.accountHolder = accountHolder;
                this.balance = balance;
            }

            public void deposit(double amount) {
                balance += amount;
            }

            public void displayBalance() {
                System.out.println("Account Holder: " + accountHolder);
                System.out.println("Balance: " + balance);
            }
        }

        BankAccount account = new BankAccount("Swanand", 1000);

        account.deposit(3500);

        account.displayBalance();
    }
}