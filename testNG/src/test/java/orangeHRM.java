import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

/*
open application
test logo presense
login
logout
 */
public class orangeHRM {
    WebDriver driver;
    @Test(priority = 1)
    void openApp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("openedApp successfully");
    }
    @Test(priority = 2)
    void testLogo() throws InterruptedException {
        Thread.sleep(3000);
        boolean status= driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        if(status){
            System.out.println("logo displayed");
        }
        else{
            System.out.println("logo not displayed");
        }

    }
    @Test(priority = 3)
    void testLogin(){
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        System.out.println("login successfull");
    }
    @Test(priority = 4)
    void CloseApp(){
        driver.quit();
        System.out.println("closed app successfully");
    }
}
