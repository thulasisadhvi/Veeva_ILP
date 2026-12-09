package src.MethodOverloading;

class MathUtil{
    public int max(int a,int b){
        return Math.max(a,b);
    }
    public int max(int a,int b,int c){
        return Math.max(Math.max(a,b),c);
    }
    public double max(double a,double b){
        return Math.max(a,b);
    }
}
public class overloading2 {
    public static void main(String[] args){
        MathUtil c=new MathUtil();
        System.out.println(c.max(2,3));
        System.out.println(c.max(2,3,4));
        System.out.println(c.max(2.0,3.0));
    }
}
