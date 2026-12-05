import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {

    @Test(priority = 1)
    void openApp(){
        System.out.println("open app");
    }
    @Test(priority = 2,dependsOnMethods = {"openApp"})
    void login(){
        System.out.println("login");
    }
    @Test (priority = 3,dependsOnMethods = {"login"})
    void search(){
        System.out.println("searching");
        Assert.fail();
    }
    @Test(priority = 4,dependsOnMethods = {"search","login"})
    void advsearch(){
        System.out.println("advsearching");
    }
    @Test(priority = 5,dependsOnMethods = {"login"})
    void logout(){
        System.out.println("logout");
    }
    @Test(priority = 6,dependsOnMethods = {"openApp"})
    void closeApp(){
        System.out.println("open app");
    }

}
