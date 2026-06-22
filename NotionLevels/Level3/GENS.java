class GENS {

    static class Box<T> {

        T data;

        void setData(T data) {
            this.data = data;
        }

        T getData() {
            return data;
        }
    }
    static class Pair<K,V>{
        K rollno;
        V name;

        void setpair(K rollno,V name){
            this.rollno=rollno;
            this.name=name;
        }

        K getRollNo() {
            return rollno;
        }

        V getName() {
            return name;
        }

    }

    public static void main(String[] args) {

//        Box<String> nameBox = new Box<>();
//        nameBox.setData("Swanand");
//        System.out.println(nameBox.getData());
//
//        Box<Integer> ageBox = new Box<>();
//        ageBox.setData(22);
//        System.out.println(ageBox.getData());
//
//        Box<Double> salaryBox= new Box<>();
//        salaryBox.setData(50000.90);
//        System.out.println(salaryBox.getData());

        Pair<Integer,String> student = new Pair<>();
        student.setpair(21,"swanand");
        System.out.println(student.getName());
        System.out.println(student.getRollNo());


    }
}