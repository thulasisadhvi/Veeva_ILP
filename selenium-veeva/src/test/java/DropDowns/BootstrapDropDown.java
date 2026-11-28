package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class BootstrapDropDown {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://qapracticehub.com/#selection");
        driver.manage().window().fullscreen();

        driver.findElement(By.xpath("//span[@id='frameworks-multi-select-value']")).click();

        //select single option
//        driver.findElement(By.xpath("//input[@id='framework-cypress']")).click();
//        Thread.sleep(2000);

        List<WebElement> options=driver.findElements(By.xpath("//div[@class=\"multi-select-panel\"]//label"));
        System.out.println(options.size());

        for(WebElement element:options){
            String op =element.getText();
            System.out.println(op);
            if(op.equals("Playwright") || op.equals("Appium") || op.equals("TestNG")){
                element.click();
            }
        }
        Thread.sleep(2000);
        driver.quit();

    }
}
