package grouping;

import org.testng.annotations.Test;

public class SignupTesting {
    @Test (priority = 1,groups={"regression"})
    void signupByEmail(){
        System.out.println("signing up by email");
    }
    @Test (priority = 1,groups={"regression"})
    void signupByFacebook(){
        System.out.println("signing up by facebook");
    }
    @Test (priority = 1, groups= { "regression" } )
    void signupByTwitter(){
        System.out.println("signing up by twitter");
    }
}
