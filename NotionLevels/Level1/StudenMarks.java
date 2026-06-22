import java.util.Scanner;
class StudentMarks{
    public static void main (String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the name of student :");
        String name=sc.next();

        System.out.println("Enter the name of Subject 1 & Marks :");
        String sub1=sc.next();
        int marks1=sc.nextInt();

        System.out.println("Enter the name of Subject 2 & Marks :");
        String sub2=sc.next();
        int marks2=sc.nextInt();

        System.out.println("Enter the name of Subject 3 & Marks :");
        String sub3=sc.next();
        int marks3=sc.nextInt();

        //marks calculatation
        int total=marks1+marks2+marks3;
        int average=total/3;
        String grade;

        if(average>= 90){
            grade="A";
        } else if (average >=75 && average<90) {
            grade="B";
        } else if (average <75 && average>=50) {
            grade="C";
        } else if (average <50 && average>=35) {
            grade="D";
        }else {
            grade="Fail !!";
        }

        //Result
        System.out.println("======= Student Result =========");
        System.out.println("subject 1 : "+sub1+"      marks : "+marks1);
        System.out.println("subject 2 : "+sub2+"      marks : "+marks2);
        System.out.println("subject 3 : "+sub3+"      marks : "+marks3);
        System.out.println("-------------------------------------------");

        System.out.println("AVERAGE SCORE =====> "+average);
        System.out.println("GRADE =====> "+grade);

    }
}