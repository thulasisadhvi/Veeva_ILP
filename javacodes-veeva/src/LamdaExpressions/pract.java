package src.LamdaExpressions;

import java.util.*;

interface Validator<T>{
    boolean Validate(T t);
}
public class pract {
    public static void main(String[] args){
        Validator<String> str=(x)->x.length()>=6;
        System.out.println(str.Validate("java"));
        System.out.println(str.Validate("coding"));

        List<Integer> numbers = new ArrayList<>(
                Arrays.asList(50, 10, 40, 20, 30)
        );

        numbers.sort((a, b) -> a - b);
        System.out.println(numbers);

        List<String> names = new ArrayList<>(
                Arrays.asList("Apple", "Cat", "Banana", "Dog")
        );

        names.sort((a, b) ->
                Integer.compare(a.length(), b.length())
        );

        System.out.println(names);
        Map<String,Integer> mp=new HashMap<>();
        mp.put("sad",23);
        mp.put("aditya",3);
        mp.put("ram",2);
        mp.put("raju",34);
        mp.forEach((name,id)->System.out.println(name+":"+id));

        List<Integer> values = new ArrayList<>(
                Arrays.asList(10, 15, 20, 25, 30)
        );
        values.removeIf(n->n==10);
        System.out.println(values);
        values.replaceAll(n->n*2);
        System.out.println(values);
    }
}
