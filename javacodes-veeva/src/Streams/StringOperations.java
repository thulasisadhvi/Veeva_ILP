package src.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringOperations {
    public static void main(String[] args){
        List<String> names = Arrays.asList(
                "Rahul", "Priya", "Akhil", "Ravi",
                "Anjali", "Rahul", "Kiran", "Arun"
        );
        names.stream()
                .filter(s->s.startsWith("A"))
                .forEach(s->System.out.print(s+"\t"));
        System.out.println();

        names.stream()
                .map(s->s.toUpperCase())
                .forEach(s->System.out.print(s+"\t"));
        System.out.println();

        names.stream()
                .filter(s->s.length()>4)
                .forEach(s->System.out.print(s+"\t"));
        System.out.println();

        names.stream()
                        .sorted((a,b)->Integer.compare(a.length(),b.length()))
                .forEach(s->System.out.print(s+"\t"));
        System.out.println();

        String joined=names.stream()
                .collect(Collectors.joining(","));
        System.out.println(joined);

    }
}
