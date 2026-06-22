class Student{
    String name ;
    int age;

    Student(String name , int age){
        this.name=name;
        this.age=age;
    }

    void study(){
        System.out.println("student is studying..!!");
    }

}
public class OOPprc{
    public static void main (String args[]){

        Student s = new Student("Swanand", 22);
        Student s1 = new Student("Rohit", 25);


        System.out.println("Student name : "+ s1.name);
        System.out.println("Student age : "+ s1.age);

    }
}
