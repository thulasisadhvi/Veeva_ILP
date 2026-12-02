package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DoubleClick {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/#");
        Thread.sleep(2000);
        WebElement box1= driver.findElement(By.xpath("//input[@id='field1']"));
        WebElement box2= driver.findElement(By.xpath("//input[@id='field2']"));
        WebElement button= driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
        box1.clear();
        box1.sendKeys("Sadhvi");
        Actions act =new Actions(driver);
        act.doubleClick(button).perform();
        Thread.sleep(2000);
        if(box1.getAttribute("value").equals(box2.getAttribute("value"))){
            System.out.println(box1.getAttribute("value"));
            System.out.println(box2.getAttribute("value"));
            System.out.println("successfully copied");
        }
        else{
            System.out.println("not successfully copied");
        }

        driver.quit();

    }
}
