package src.immutability;
import java.util.ArrayList;
import java.util.List;

final class Student {

    private final String name;
    private final List<String> subjects;

    Student(String name, List<String> subjects) {
        this.name = name;
        this.subjects = new ArrayList<>(subjects);
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return new ArrayList<>(subjects);
    }
}

public class Immutable1 {

    public static void main(String[] args) {

        List<String> sub = new ArrayList<>();

        sub.add("Java");
        sub.add("Python");

        Student s = new Student("Thulasi", sub);

        System.out.println(s.getName());
        System.out.println(s.getSubjects());

        sub.add("C++");

        System.out.println(s.getSubjects());
    }
}
