import java.util.Scanner;
public class AtmMachine {

    public static void main (String args[]){
        int balance=0 ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the account holder name : ");
        String AccountHolderName = sc.next();

        System.out.print("Enter the choice for operation : ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:

        }



        System.out.println("Amount to deposit in account : ");
        int deposit = sc.nextInt();

        balance=balance+deposit;

        System.out.println("balance in "+AccountHolderName +"'s account : "+balance);

        System.out.println("Amount to withdraw from account : ");
        int withdraw = sc.nextInt();

        System.out.println("balance remaining in " +AccountHolderName +"'s account after withdarwing  : "+(balance-withdraw));

    }


}
