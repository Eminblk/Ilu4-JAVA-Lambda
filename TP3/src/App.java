import java.util.ArrayList;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.List;

public class App {

    public static int fact(int n) {
        return IntStream.rangeClosed(1, n)
                        .reduce(1, (a, b) -> a * b);
    }

    public static boolean pair(int n ){
        int nbChiffre = 0 ;
        while(n>9){
            n = n/10;
            nbChiffre++;
        }
        nbChiffre++;
        return nbChiffre%2==0;
    }
    
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");


        List<Integer> fact10 = new ArrayList<>();
        for(int i = 0 ; i < 10 ;  i++){
            fact10.add(fact(i));
        }

        System.out.println(" Liste des 10 premières factorielles : " + fact10);
        System.out.println(pair(22));

        Stream.iterate(0, x -> x+1)
                .limit(10)
                .map(App::fact)
                .forEach(System.out::println);

        Stream.iterate(0, x->x+1)
            .map(App::fact)
            .filter(App::pair)
            .limit(4)
            .forEach(System.out::println);
    }
}
