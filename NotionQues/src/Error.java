public class Error {
    public interface Flyable {
        int MAX_HEIGHT = 10000;

        void fly();
        void land();

        // Intern added this — is it valid?
        default void refuel() {
            System.out.println("Refueling...");
        }
    }
}
