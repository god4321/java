import java.util.Arrays;
import java.util.List;

public class Streams {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(5, 2, 8, 2, 1, 9, 4, 8, 6);

        List<Integer> result = numbers.stream()
                .filter(n -> n > 2)      // Keep numbers > 2
                .distinct()              // Remove duplicates
                .map(n -> n * 10)        // Multiply by 10
                .sorted()                // Sort ascending
                .limit(4)                // Take first 4 elements
                .toList();               // Collect into List

        System.out.println(result);

        long count = result.stream().count();

        System.out.println("Count = " + count);

        result.forEach(System.out::println);
    }
}