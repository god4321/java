import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

class Sets{
    public static void main (String[] args){
        HashSet<String> hs = new HashSet<>();
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        TreeSet<String> ts = new TreeSet<>();
// HAas Set ----> Random order
        hs.add("java");
        hs.add("spring");
        hs.add("sql");
        hs.add("java");
        hs.add("react");
        hs.add("sql");
//LinkedHashSet -------> Insertion order
        lhs.add("java");
        lhs.add("spring");
        lhs.add("sql");
        lhs.add("java");
        lhs.add("react");
        lhs.add("sql");
//Tree set ------> sorting order
        ts.add("java");
        ts.add("spring");
        ts.add("sql");
        ts.add("java");
        ts.add("react");
        ts.add("sql");

        System.out.println(hs);
        System.out.println(lhs);
        System.out.println(ts);

    }
}