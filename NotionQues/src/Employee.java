import java.sql.SQLOutput;

class Employee {
    private String name;
    private double salary;

    public void setSalary(double salary) {
        if(salary<0){
            System.out.println("invalid !!!");
        }
        else {
            this.salary = salary;
        }
    }
    public static void main (String args[]){
        Employee emp = new Employee();

        emp.name="Xysghj";
        emp.setSalary(5000);

        System.out.println("name : "+emp.name);
        System.out.println("salary : "+emp.salary);

    }
}
