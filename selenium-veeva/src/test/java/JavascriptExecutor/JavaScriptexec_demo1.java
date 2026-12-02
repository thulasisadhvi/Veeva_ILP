package JavascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JavaScriptexec_demo1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/#");
        WebElement element= driver.findElement(By.xpath("//input[@id='name']"));
        JavascriptExecutor js=(JavascriptExecutor) driver;
        //ChromeDriver driver = new ChromeDriver();
        //JavascriptExecutor js=Driver; ->> see hieraarchy as chrome driver is child we can directly assign
        js.executeScript("arguments[0].setAttribute('value','john')",element);
        Thread.sleep(2000);
        WebElement button=driver.findElement(By.xpath("//input[@id='male']"));
        js.executeScript("arguments[0].click()",button);
        Thread.sleep(2000);
        driver.quit();


    }
}
