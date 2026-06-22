@FunctionalInterface
interface Delivery{
    void delivering();

}

public class Lamb{
    public static void main(String args[]){
        Delivery d=() -> System.out.println("delivering using bike..!!");
        d.delivering();
    }
}