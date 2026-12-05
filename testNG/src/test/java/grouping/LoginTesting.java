package grouping;

import org.testng.annotations.Test;

public class LoginTesting {
    @Test (priority = 1,groups={"sanity"})
    void loginByEmail(){
        System.out.println("login by email");
    }
    @Test (priority = 1,groups={"sanity"})
    void loginByFacebook(){
        System.out.println("login by Facebook");
    }
    @Test (priority = 1,groups={"sanity"})
    void loginByTwitter(){
        System.out.println("login by Twitter");
    }
}
