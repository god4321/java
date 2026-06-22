class Accounts{
    public String AccHolderName;
    public int AccountNo;
    public double balance;

    Accounts(String AccHolderName,int AccountNo ,double balance){
        this.AccHolderName=AccHolderName;
        this.AccountNo=AccountNo;
        this.balance=balance;
    }

    public void deposit(double amount){
        balance = balance+amount;
    }

    public void withdraw(double amount){
        balance = balance -amount;
    }

    public void accdetails(){
        System.out.println("Account Number: " + AccountNo);
        System.out.println("Holder Name: " + AccHolderName);
        System.out.println("Balance: " + balance);
    }

}

class SavingAccount extends Accounts{
    private double interestrate =4;

    SavingAccount(String AccHolderName,int AccountNo ,double balance,double interestrate){
        super(AccHolderName,AccountNo,balance);
        this.interestrate=interestrate;
    }

    void calculateINTrate(){
        super.accdetails();
        double interest = balance * interestrate / 100;
        System.out.println("Interest rate : "+interest);

    }

}

class SalaryAccount extends Accounts{
    String companyName;
    double monthlySalary;

    SalaryAccount(String AccHolderName,int AccountNo ,double balance,String companyName,double monthlySalary){
        super(AccHolderName,AccountNo,balance);
        this.companyName=companyName;
        this.monthlySalary=monthlySalary;
    }

    void creditSalary(){
        super.accdetails();
        System.out.println("Company Na me : "+companyName);
        System.out.println("Monthly Salary : "+monthlySalary);
    }

}
public class BankingSystem {
    public static void main (String args[]){

//        SavingAccount saving= new SavingAccount("swanand",78654321,3000,4);
//        saving.calculateINTrate();

        SalaryAccount salary = new SalaryAccount("swanand",78654321,3000,"Luppiter",20000);
        salary.creditSalary();
        salary.deposit(20000);
        System.out.println("============== After update ===============");
        salary.creditSalary();

    }
}