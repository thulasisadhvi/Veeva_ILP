package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Autosuggestion2 {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.bjs.com/");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@placeholder='What are you looking for today?']")).sendKeys("water");
        Thread.sleep(2000);
        List<WebElement> options=driver.findElements(By.xpath("//div[@class='container search-suggestion']//div[@data-cnstrc-item-section=\"Search Suggestions\"]"));
        System.out.println("Total suggestions: " + options.size());
        for(WebElement op : options){
            System.out.println(op.getText());
            if(op.getText().equals("watermelon")){
                op.click();
                break;
            }
        }

        driver.quit();
    }
}
