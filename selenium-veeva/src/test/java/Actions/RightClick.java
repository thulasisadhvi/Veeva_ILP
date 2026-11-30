package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class RightClick {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        Thread.sleep(2000);
        WebElement element= driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
        Actions act =new Actions(driver);
        act.contextClick(element).perform();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        driver.quit();

    }
}
