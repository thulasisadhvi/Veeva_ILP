package src.Practice;

import java.util.ArrayList;
import java.util.List;

final class StudentRecord {

    private final int id;
    private final String name;
    private final List<String> subjects;

    public StudentRecord(
            int id,
            String name,
            List<String> subjects) {

        this.id = id;
        this.name = name;

        // Defensive copy
        this.subjects = new ArrayList<>(subjects);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {

        // Return an unmodifiable view
        return List.copyOf(subjects);
    }

    @Override
    public String toString() {
        return "StudentRecord{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}

public class pract8  {

    public static void main(String[] args) {

        List<String> originalSubjects = new ArrayList<>();

        originalSubjects.add("Java");
        originalSubjects.add("Python");

        StudentRecord student =
                new StudentRecord(101, "Rahul", originalSubjects);

        System.out.println("Before modification:");
        System.out.println(student);

        // Attempt 1: Modify original list
        originalSubjects.add("C++");

        System.out.println("\nAfter modifying original list:");
        System.out.println(student);

        // Attempt 2: Modify returned list
        List<String> returnedSubjects = student.getSubjects();

        try {
            returnedSubjects.add("JavaScript");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot modify returned list!");
        }

        System.out.println("\nFinal student details:");
        System.out.println(student);
    }
}
