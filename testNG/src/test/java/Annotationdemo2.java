import org.testng.annotations.*;

public class Annotationdemo2 {
    @Test(priority = 1)
    public void search() {
        System.out.println("searching");
    }
    @BeforeMethod
    public void login() {
        System.out.println("before method");
    }

    @AfterMethod
    public void logout() {
        System.out.println("After method");
    }
    @Test (priority = 2)
    public void advSearch() {
        System.out.println("adv searching");
    }
    @BeforeClass
    public void openApp(){
        System.out.println("before class");
    }
    @AfterClass
    public void closeApp(){
        System.out.println("After class");
    }
    @BeforeSuite
    void beforesuit(){
        System.out.println("before suite");
    }
    @AfterSuite
    void Aftersuit(){
        System.out.println("After suite");
    }
    @BeforeTest
    void before(){
        System.out.println("before testt");
    }
    @AfterTest
    void After(){
        System.out.println("After testt");
    }
}
