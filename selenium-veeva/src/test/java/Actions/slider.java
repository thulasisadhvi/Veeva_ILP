package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class slider {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/#");
        //div[@id='HTML7']//span[1]
        WebElement min_slider= driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
        System.out.println(min_slider.getLocation());
        //min_slider.getLocation().getX()
       // min_slider.getLocation().getY()
        Actions act=new Actions(driver);
        act.dragAndDropBy(min_slider,900,2042).perform();
        System.out.println(min_slider.getLocation());
        Thread.sleep(2000);
//        WebElement max_slider=driver.findElement(By.xpath("//div[@id='HTML7']//span[2]"));
//        System.out.println(max_slider.getLocation());
//        act.dragAndDropBy(max_slider,900,2042);
//        System.out.println(max_slider.getLocation());
//        Thread.sleep(2000);
        driver.quit();
    }
}
