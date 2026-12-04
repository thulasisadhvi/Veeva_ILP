package SuitesAndTests;

import org.testng.annotations.*;

public class class3 {
    @BeforeSuite
    void before(){
        System.out.println("before suite");
    }
    @Test
    void test(){
        System.out.println("test3");
    }
    @AfterSuite
    void After(){
        System.out.println("After suite");
    }
}
