package src.Streams;

import java.util.Arrays;
import java.util.List;

public class IntermediateOperations {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(
                10, 20, 15, 30, 25, 40, 10, 20, 50
        );
        numbers.stream()
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .filter(n->n%2==0)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .filter(n->n%2!=0)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .filter(n->n>20)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .map(n->n*n)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .map(n->n.toString()+"\t")
                .forEach(System.out::print);//::print dont take argument ::print ==print(n)

        System.out.println();

        numbers.stream()
                .distinct()
               // .map(n->n+"/t") it makes stream into a string
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .sorted()
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .sorted((a,b)->b-a)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .limit(3)
                .forEach(n->System.out.print(n+"\t"));

        System.out.println();

        numbers.stream()
                .skip(2)
                .forEach(n->System.out.print(n+"\t"));



    }
}
