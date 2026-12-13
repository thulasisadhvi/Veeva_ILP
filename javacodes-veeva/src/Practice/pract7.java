package src.Practice;

import java.util.ArrayList;
import java.util.List;

class Section {
    private String sectionName;

    public Section(String sectionName) {
        this.sectionName = sectionName;
    }

    public void displaySection() {
        System.out.println("Section: " + sectionName);
    }
}
class Library{
    private List<Book> books;
    private String libraryName;
    private List<Section> sections;
    public Library(String libraryName, List<Book> books) {
        this.libraryName = libraryName;
        this.books = books;//Aggregation: receives existing Book objects

        // Composition: Library creates its own Sections
        this.sections = new ArrayList<>();
        sections.add(new Section("Science"));
        sections.add(new Section("Technology"));
    }

}
class Book{
    private int bookId;
    private String title;
    private Author author;

    public Book(int bookId, String title, Author author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }
    public String getTitle() {
        return title;
    }

    public void displayBook() {
        System.out.println("bookid :"+bookId +"\t"+"title:"+ title  +"\t"+ "author:"+author.getName());
    }
}
class Author{
    private String name;
    Author(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}
class Member{
    private int memberId;
    private String name;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }
    public void borrowBook(Book book) {
        System.out.println(name + " borrowed " + book.getTitle());
    }
//    The Member interacts with a Book through a method parameter.
//    Both objects can exist independently. This is association.
}
public class pract7 {
    public static void main(String[] args){
        // Author objects
        Author author1 = new Author("James Gosling");
        Author author2 = new Author("Joshua Bloch");

        // Book objects created independently
        Book book1 = new Book(101, "Java Basics", author1);
        Book book2 = new Book(102, "Effective Java", author2);

        List<Book> bookList = new ArrayList<>();
        bookList.add(book1);
        bookList.add(book2);

        // Library receives existing Book objects
        Library library = new Library("Central Library", bookList);

        // Member object
        Member member = new Member(1, "Rahul");

        // Association
        member.borrowBook(book1);

    }
}
