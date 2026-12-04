import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoft {
    @Test
    void hard(){
        String exp_title = "Opencart";
        String act_title = "Openshot";
        Assert.assertEquals(exp_title, act_title);
        System.out.println("after assert");
    }
    @Test
    void soft(){
        String exp_title = "Opencart";
        String act_title = "Openshot";
        SoftAssert sf=new SoftAssert();
        sf.assertEquals(exp_title, act_title);
        System.out.println("after assert");
        sf.assertAll();
    }
}
