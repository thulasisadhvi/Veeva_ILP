package src.Inheriatance;

class person{
    String name;
    String age;
    person(String name,String age){
        this.name=name;
        this.age=age;
    }
    public String getDetails(){
        return "name:"+this.name+",age:"+this.age;
    }
}
class Student extends person{
    String rollno;
    Student(String name,String age,String rollno){
        super(name, age);
        this.rollno=rollno;
    }
    @Override
    public String getDetails(){
        return "name:"+this.name+",age:"+this.age+",roll no :"+this.rollno;
    }
}
class Teacher extends person{
    String subject;
    Teacher(String name,String age,String subject){
        super(name, age);
        this.subject=subject;
    }
    @Override
    public String getDetails(){
        return "name:"+this.name+",age:"+this.age+",subject :"+this.subject;
    }
}

public class inheritancedemo2 {
    public static void main(String[] args){
        person m= new Student("sadhvi","20","333");
        System.out.println(m.getDetails());
        person s= new Teacher("sara","22","science");
        System.out.println(s.getDetails());

    }
}
