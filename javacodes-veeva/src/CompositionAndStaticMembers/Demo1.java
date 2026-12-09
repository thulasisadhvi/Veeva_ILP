package src.CompositionAndStaticMembers;

import java.util.ArrayList;
import java.util.List;

class Book{
    String title;
    Book(String title){
        this.title=title;
    }
}
class Library {
    List<Book> lis=new ArrayList<>();

    void addBook(Book b){
        lis.add(b);
    }
    int getCount(){
        return lis.size();
    }
}
class Member{
    static int count=0;
    Member(){
        count++;
    }
    static void getCount(){
        System.out.println(count);
    }
}
public class Demo1 {
    public static void main(String [] args){
        Member m1=new Member();
        Member.getCount();
        Member m2=new Member();
        Member.getCount();//as static count we can directly call by class.get method so we made method static
        Member m3=new Member();
        m3.getCount();
        Book a=new Book("love");
        Book b=new Book("humour");
        Book c=new Book("revenge");
        Library l=new Library();
        l.addBook(a);
        l.addBook(b);
        l.addBook(c);
        System.out.println(l.getCount());
    }
}
