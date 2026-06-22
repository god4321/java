class FunctionalIn{
    @FunctionalInterface
    public interface Predicate<T> {

        boolean test(T t);
    }
    public static void main (String args[]){
        Predicate<Integer> p = n -> n>10;

        System.out.println(p.test(15));
    }
}