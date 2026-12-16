package src.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class nestedList {
    public static void main(String[] args){
        List<List<Integer>> nestedNumbers = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );

        nestedNumbers.stream()
                .flatMap(List::stream)
                .forEach(n->System.out.print(n+"\t"));
        System.out.println();

        nestedNumbers.stream()
                .flatMap(List::stream)
                .filter(n->n%2==0)
                .forEach(n->System.out.print(n+"\t"));
        System.out.println();

        int totalSum=
                nestedNumbers.stream()
                        .flatMap(List::stream)
                        .filter(n->n%2==0)
                        .reduce(0,(a,b)->a+b);
        System.out.println(totalSum);

//        Optional<Integer> totalSum2=
//                nestedNumbers.stream()
//                        .flatMap(List::stream)
//                        .filter(n->n%2==0)
//                        .reduce((a,b)->a+b);
//        int totalSum3=
//                nestedNumbers.stream()
//                        .flatMap(List::stream)
//                        .filter(n->n%2==0)
//                        .mapToInt(Integer::intValue)
//                        .sum();

        nestedNumbers.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                        .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        List<Integer> ls=nestedNumbers.stream()
                .flatMap(List::stream)
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.print(ls);

        System.out.println();



    }
}
