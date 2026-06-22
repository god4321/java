import java.util.*;

class HospitalQueue{

    static Queue <String> patients = new LinkedList<>();

    //To add patients
    public static void addPatient(String Pname){
        if(patients.add(Pname)){
            System.out.println("Patient added successfully..!!");
        }else{
            System.out.println("invalid...");
        }
    }

    //to call next patient
    public static void callNxt(){
        if(!patients.isEmpty()){
            String patient = patients.poll();
            System.out.println(patient + " completed. Call Next Patient!");
        } else {
            System.out.println("No Patients In Queue");
        }
    }

    //view nxt patient
    public static void nxtpatient(){
        if(!patients.isEmpty()){
            System.out.println("Next Patient: " + patients.peek()
            );
        } else {
            System.out.println("No Patients In Queue");
        }
    }

    //Display patient in queuq
    public static void showpatient(){
        if(patients.isEmpty()){
            System.out.println("No Patients In Queue");
            return;
        }
        System.out.println("Patients In Queue:");
        for(String patient : patients){
            System.out.println(patient);
        }
    }

    //count of patients
    public static void countpatients(){
        System.out.println("Number of patients in queue : "+patients.size());
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);


        while(true){
            System.out.println("---------- Hospital QUEUE System -------------");
            System.out.println("1 Add Patient");
            System.out.println("2 Call Next Patient");
            System.out.println("3 View Next Patient");
            System.out.println("4 Display Queue");
            System.out.println("5 Count Patients");
            System.out.println("6 Exit");

            System.out.println("Enter ur choice of operation : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Add patient Name : ");
                    String Pname = sc.nextLine();
                    addPatient(Pname);
                    break;

                case 2:
                    System.out.println("Done with current patient...calling next");
                    callNxt();
                    break;

                case 3:
                    nxtpatient();
                    break;

                case 4:
                    showpatient();
                    break;

                case 5:
                    countpatients();
                    break;

                case 6:
                    System.out.println("program closed....");
                    sc.close();
                    return;
                default:
                    System.out.println("invalid choicee....!!");

            }
        }
    }
}