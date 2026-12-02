package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseHoverActions {
    public static void main(String []args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/#");
        Thread.sleep(2000);
        WebElement element1= driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
        WebElement element2= driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
        Actions act=new Actions(driver);
        act.moveToElement(element1).moveToElement(element2).click().build().perform();
        Thread.sleep(2000);
        driver.quit();
    }
}
