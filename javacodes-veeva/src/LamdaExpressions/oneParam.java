package src.LamdaExpressions;
interface root{
    abstract int sqroot(int n);
}
public class oneParam {
    public static void main(String[] args){
        root a=(n)->{
           return  n*n;
        };
        System.out.println(a.sqroot(5));
    }
}
