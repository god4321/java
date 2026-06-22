import java.util.*;
class QueuePracs{
    public static void main(String args[]){

        Queue <String> students = new LinkedList<>();

        students.add("swanand");
        students.add("rohit");
        students.add("virat");
        students.add("hardik");

        System.out.println(students);
        System.out.println(students.peek());

        students.poll();
        System.out.println(students);
        System.out.println(students.size());

        System.out.println(students.isEmpty());

    }
}