package SuitesAndTests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class class2 {
    @BeforeTest
    void before(){
        System.out.println("before testt");
    }
    @Test
    void test(){
        System.out.println("test2");
    }
}
