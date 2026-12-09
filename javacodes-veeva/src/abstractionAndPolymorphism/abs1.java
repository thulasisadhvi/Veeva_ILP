package src.abstractionAndPolymorphism;

import java.util.ArrayList;
import java.util.List;

abstract class Shape{
   abstract double area();
}
class Circle extends Shape{
    final double pi=3.14;
    int radius;
    Circle(int radius){
        this.radius=radius;
    }
    @Override
    double area(){
        return (pi*radius*radius);
    }
}
class Rectangle extends Shape{
    int width;
    int height;
    Rectangle(int width,int height){
        this.width=width;
        this.height=height;
    }

    @Override
    double area() {
        return width*height;
    }
}
class ShapeUtil{
    static double total=0;
    static double  TotalArea (List<Shape> shapes){
        for(Shape s: shapes){
            System.out.println(s.area());
            total+= s.area();
        }
        return total;
    }
}
public class abs1 {
    public static void main(String[] args){
        Shape s1=new Circle(4);
        Shape s2=new Rectangle(4,5);
        List<Shape>shapes=new ArrayList<>();
        shapes.add(s1);
        shapes.add(s2);
        System.out.println(ShapeUtil.TotalArea(shapes));
    }
}





