import org.testng.annotations.Test;

public class FirstTest {
    @Test (priority = 1)
    void oppApp(){
        System.out.println("open app Success");
    }
    @Test (priority = 2)
    void login(){
        System.out.println("login Success");
    }
    @Test (priority = 4)
    void closeApp(){
        System.out.println("closing app");
    }
    @Test (priority = 3)
    void logout(){
        System.out.println("logout Success");
    }
}
