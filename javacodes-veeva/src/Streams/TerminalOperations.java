package src.Streams;

import java.util.*;
import java.util.stream.Collectors;

public class TerminalOperations {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(
                10, 20, 15, 30, 25, 40, 10, 20, 50
        );
//        List<Integer> ls=numbers.stream()
//                .collect(Collectors.toList());
//        System.out.print(ls.size());
        Long size=numbers.stream()
                .count();
        System.out.println(size);

        Optional<Integer> maxm=numbers.stream()
                .max(Integer::compareTo);
        // Or: .max(Comparator.naturalOrder());
        System.out.println(maxm);

//        OptionalInt maxm = numbers.stream()
//                .mapToInt(Integer::intValue)
//                .max();
//
//        System.out.println(maxm); // Output: OptionalInt[50]

//        Optional<Integer> minm=numbers.stream()
//                //.min(Integer::compareTo);
//        .min(Comparator.naturalOrder());
//        System.out.println(minm);

        OptionalInt minm = numbers.stream()
                .mapToInt(Integer::intValue)
                .min();

        System.out.println(minm); // Output: OptionalInt[50]

        int total=numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(total);


        int totalSum=numbers.stream()
                .reduce(0,(a,b)->a+b);

        System.out.println(totalSum);

        Optional<Integer> sums=numbers.stream()
                .reduce((a,b)->a+b);
        //Optional<Integer>: Calling sums.orElse(0)

        System.out.println(sums);

        OptionalDouble avg=numbers.stream()
                .mapToDouble(Integer::doubleValue)//input::to type
                .average();

        System.out.println(avg);

        boolean is=numbers.stream()
                .anyMatch(n->n>45);

        System.out.println(is);

        boolean isAll=numbers.stream()
                .allMatch(n->n>0);

        System.out.println(isAll);

        boolean isAllNone =numbers.stream()
                .noneMatch(n->n<0);

        System.out.println(isAllNone);

        Optional<Integer> first=numbers.stream()
                .filter(n->n>10)
                .findFirst();

        System.out.println(first);

        Set<Integer> set=numbers.stream()
                .filter(n->n>1)
                .collect(Collectors.toSet());
        System.out.println(set);

        List<Integer> ls=numbers.stream()
                .filter(n->n>1)
                .collect(Collectors.toList());
        System.out.println(ls);








    }
}
