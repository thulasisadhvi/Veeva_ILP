package src.LamdaExpressions;
interface add{
    abstract int addition(int n,int m);
}
public class twoParam {
    public static void main(String[] args){
        add  a=(n,m)->{
            int sum = n + m;
            int result = sum * 2;
            return result;
        };
        //(x,y)-> x+y;
        System.out.println(a.addition(5,26));
    }
}
