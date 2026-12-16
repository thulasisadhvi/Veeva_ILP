package src.LamdaExpressions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class pract4 {
    public static void main(String[] args){
        List<Integer> l1=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,99,10));

        l1.forEach(n->System.out.print(n+"\t"));
        System.out.println();

        l1.removeIf(n->n<2);
        System.out.println(l1);

        l1.sort((a,b)->a.compareTo(b));
        System.out.println(l1);

        l1.sort((a,b)->b.compareTo(a));
        System.out.println(l1);

        ArrayList<String> names = new ArrayList<>(
                Arrays.asList("Apple", "Cat", "Banana", "Dog")
        );
        names.sort((s,t)-> Integer.compare(s.length(),t.length()));
        System.out.println(names);
       // s.length().compareTo(t.length())-> we cant do this because it length gives primitive int
        //but compare to is used Integer


    }
}
