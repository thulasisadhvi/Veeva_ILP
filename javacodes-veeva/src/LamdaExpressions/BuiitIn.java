package src.LamdaExpressions;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BuiitIn {
    public static void main(String[] args){
        Consumer c=x->System.out.println(x);//it has void method called accept which accept an object
        c.accept(8);
        Function <Integer,Float> a=x-> (float) (x/2);
        System.out.println(a.apply(7));
        Supplier<Double>b=()->Math.random();
        System.out.println( b.get());
        Predicate<Integer> p=x->x>20;
        System.out.println(p.test(100));
        ArrayList<Integer> list=new ArrayList<Integer>(List.of(1,2,4,5,6,7,7));
        list.forEach(x->System.out.print(x+"\t"));//for each takes consumer and it has iterator inside a loop


    }
}
