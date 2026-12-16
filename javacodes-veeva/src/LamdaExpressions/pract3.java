package src.LamdaExpressions;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class pract3 {
    public static void main(String [] args){
        Predicate<Integer> p=(n)->n>0;
        System.out.println( p.test(80));
        System.out.println(p.test(-5));

        Predicate<String> s=(str)->{return str!=null &&!str.isEmpty() && str.toUpperCase().startsWith("A");};
        System.out.println(s.test("aditya"));
        System.out.println(s.test("ditya"));

        Function<String, Integer> f = str -> str.length();
        int length = f.apply("Automation");
        System.out.println(length);

        Function<Integer,Integer> f2=n->n*n*n;
        System.out.println(f2.apply(6));

        Consumer<String> c=(word)->{
            System.out.println(word.toUpperCase());
        };
        c.accept("sadhviii");

        Supplier<Double> sup=()->Math.random();
        System.out.println(sup.get());



        System.out.println();
    }
}
