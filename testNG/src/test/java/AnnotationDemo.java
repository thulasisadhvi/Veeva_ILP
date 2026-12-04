import org.testng.annotations.*;

public class AnnotationDemo {
        @Test(priority = 1)
        public void search() {
            System.out.println("searching");
        }
        @BeforeMethod
        public void login() {
            System.out.println("login successfull");
        }

        @AfterMethod
        public void logout() {
            System.out.println("logout successfull");
        }
        @Test (priority = 2)
        public void advSearch() {
                System.out.println("adv searching");
        }
        @BeforeClass
        public void openApp(){
                System.out.println("opening app");
        }
        @AfterClass
        public void closeApp(){
                System.out.println("closing app");
        }
}
