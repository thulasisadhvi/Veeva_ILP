package grouping;

import org.testng.annotations.Test;

public class paymentTesting {
    @Test(priority=1 , groups = {"regression","sanity","functional"})
    void paymentByRupees(){
        System.out.println("payment by rupees");
    }
    @Test(priority=2, groups = {"regression","sanity","functional"})
    void paymentByDollars(){
        System.out.println("payment by dollars");
    }
}
