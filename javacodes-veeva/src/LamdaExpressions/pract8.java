package src.LamdaExpressions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class pract8 {
    public static void main(String[] args){
//        ArrayList<Integer> array=new ArrayList<>(List.of(2,5,2,3,4,5,88,99,5,7,0));
//        Predicate<Integer> com=n->n%2!=0;
//        array.removeIf(com);
//        System.out.println(array);
//        Function<Integer,Integer> transform=n->n*n;
//        for(int i=0;i<array.size();i++){
//            array.set(i, transform.apply(array.get(i)));
//        }
//        array.forEach(n->System.out.print(n+"\t"));
        ArrayList<Integer> numbers = new ArrayList<>(
                Arrays.asList(1, 2, 3, 4, 5, 6)
        );

        // Predicate: Check even numbers
        Predicate<Integer> p = n -> n % 2 == 0;

        // Function: Square the number
        Function<Integer, Integer> f = n -> n * n;

        // Consumer: Print the result
        Consumer<Integer> c = n -> System.out.println(n);

        for (Integer n : numbers) {

            if (p.test(n)) {

                int result = f.apply(n);

                c.accept(result);
            }
        }
    }
}
