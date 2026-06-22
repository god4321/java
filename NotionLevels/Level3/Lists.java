import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
class Lists{
    public static void main(String args[]){
        List <String> movies = new ArrayList<>();
        movies.add("Avengers");
        movies.add("Batman");
        movies.add("Superman");
        movies.add("Dhurandar");
        movies.add("Ironman");

        movies.set(3,"Hitman");

//        for(int i=0;i<=movies.size()-1;i++){
//            System.out.println(movies.get(i));
//        }
        Collections.sort(movies);
        for (String i : movies){
            System.out.println(i);
        }


    }
}