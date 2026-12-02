package JavascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Scrolling {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
        JavascriptExecutor js=(JavascriptExecutor) driver;

        // scroll by pixel
//        js.executeScript("window.scrollBy(0,3000)","");
//        System.out.print(js.executeScript("return window.pageYOffset;"));

        //till elemnt is visible

        //td[normalize-space()='Antigua and Barbuda']
//        WebElement element= driver.findElement(By.xpath(" //td[normalize-space()='Antigua and Barbuda']"));
//        js.executeScript("arguments[0].scrollIntoView();",element);
//        System.out.print(js.executeScript("return window.pageYOffset;"));

        // end of document
//        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//       System.out.print(js.executeScript("return window.pageYOffset;"));

        // start of document
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.print(js.executeScript("return window.pageYOffset;"));

        driver.quit();

    }
}
