class Employee{
    private int id;
    private String name;
    private double salary;

    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary=salary;
    }

    public void showDetails(){
        System.out.println("ID : "+ id);
        System.out.println("NAME : "+ name);
        System.out.println("SALARY : "+salary);
    }

    public void updatesalary(double salary){
        this.salary=salary;
    }
}

class Developer extends Employee{
    String lang;

    Developer(int id,String name,double salary,String lang ){
        super(id,name,salary);
        this.lang=lang;
    }

    public void showDetails() {
        super.showDetails();
        System.out.println("LANGUAGE : "+lang);
    }
}

class HR extends Employee{
    int empManaged;

    HR(int id,String name,double salary,int empManaged){
        super(id,name,salary);
        this.empManaged=empManaged;
    }

    public void showDetails() {
        super.showDetails();
        System.out.println("EMPLOYEE MANAGED : "+empManaged);
    }

}

public class EMPmanagement {
    public static void main(String args[]){

        Developer d= new Developer(1,"swanand",50000,"java");
        d.showDetails();
        d.updatesalary(80000);
        System.out.println("============== After salary update ===============");
        d.showDetails();

//        HR hr=new HR(2,"Rohit",15000,2);
//        hr.showDetails();
//        hr.updatesalary(30000);
//        System.out.println("============== After salary update ===============");
//        hr.showDetails();

    }
}