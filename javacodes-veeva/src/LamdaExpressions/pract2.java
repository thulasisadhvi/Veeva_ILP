package src.LamdaExpressions;
interface longString{
    String large(String s,String t);
}
public class pract2 {
    public static void main(String[] args){
        longString strings=(s,t)->{
            if(s.length()>t.length()){
                return s;
            }
            return t;
        };
        System.out.println(strings.large("sadhvi","sad"));
    }
}
