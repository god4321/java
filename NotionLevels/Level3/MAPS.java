import java.util.HashMap;
class MAPS{
    public static void main(String[] args) {

        HashMap<Integer,String> students = new HashMap<>();

        HashMap<Integer,String> map = new HashMap<>();

        map.put(1,"Java");
        map.put(2,"Spring");
        map.put(1,"SQL");

        students.put(101,"Swanand");
        students.put(102,"Rohit");
        students.put(103,"Virat");

        System.out.println(map.get(1));
    }
}