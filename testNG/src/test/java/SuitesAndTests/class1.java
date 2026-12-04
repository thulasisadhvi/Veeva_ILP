package SuitesAndTests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class class1 {
    @AfterTest
    void After(){
        System.out.println("After testt");
    }
    @Test
    void test(){
        System.out.println("test1");
    }
}
