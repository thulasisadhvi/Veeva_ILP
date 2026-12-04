import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions {
    @Test
    void testTitle() {

        String exp_title = "Opencart";
        String act_title = "Openshot";

        /*
        if (exp_title.equals(act_title)) {
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }
        */

        // Assert.assertEquals(exp_title, act_title);

        if (exp_title.equals(act_title)) {
            System.out.println("test passed");
            Assert.assertTrue(true);
        } else {
            System.out.println("test failed");
            Assert.assertTrue(false);
        }
        //Assert.assertEquals("xyz", "xz");
        // Assert.assertEquals(123,345);
        // Assert.assertEquals("abc",123);
        // Assert.assertEquals("123",123);
        // Assert.assertNotEquals(123,123); // failed
        // Assert.assertNotEquals (123,345); //passed 5 Undo yping
        // Assert.assertTrue(true); //pass //Assert.assertTrue(false); //failed
        // Assert.assertTrue(1==2); //fail //Assert.assertTrue(1==1); //passed
        // Assert.assertFalse(1==2); //passed //Assert.assertFalse(1==1); //failed
        //Assert.fail();->direct fail the method
    }
}
