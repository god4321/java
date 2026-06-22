import java.util.Scanner;
public class Calculator {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("First Number : ");
         int a = sc.nextInt();
        System.out.print("Second Number : ");
         int b = sc.nextInt();

        System.out.println("\n1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter ur choice of operation : ");
        int choice =sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("Result : "+(a+b));
                break;
            case 2:
                System.out.println("Result : "+(a-b));
                break;
            case 3:
                System.out.println("Result : "+(a*b));
                break;
            case 4:
                System.out.println("Result : "+(a/b));
                break;
            default:
                System.out.println("something is wrong ...invalid choice!!");
        }

    }
}
