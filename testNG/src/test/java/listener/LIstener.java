package listener;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.time.Duration;
@Listeners(listener.MyListner.class)//to listen withoout xml we use this
public class LIstener {
    WebDriver driver;
    @BeforeClass

    void setup() throws InterruptedException {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Thread.sleep(3000);
    }
    @Test(priority = 1)
    void testTitle(){
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
    }

    @Test(priority = 2)
    void testUrl(){
        Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlivep/auth/login");
    }

    @Test(priority = 3,dependsOnMethods = {"testUrl"})
    void testLogo(){
        boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        Assert.assertEquals(status,true);
    }

    @AfterTest
    void teardown(){
        driver.close();
    }
}
