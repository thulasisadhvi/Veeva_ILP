package src.LamdaExpressions;

import java.util.ArrayList;

class Student{
    int roll;
    int marks;
    String name;
    Student(String name,int roll,int marks){
        this.name=name;
        this.roll=roll;
        this.marks=marks;
    }
    public String toString(){
        return name+" "+roll+" "+marks;
    }
}

public class pract5 {
    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("John",3,  75));
        students.add(new Student("Ram",1,  85));
        students.add(new Student("Sam",2,  95));


        students.sort((s1,s2)->Integer.compare(s1.name.length(),s2.name.length()));
        System.out.println(students);
        students.sort((s1, s2) ->
                Integer.compare(s1.marks, s2.marks)
        );
        System.out.println(students);

    }
}
