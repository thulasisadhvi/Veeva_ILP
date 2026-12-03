import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class ScreenShots {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/#");
        // /Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/selenium-veeva/screenshots

        // full page screenshot
       /* TakesScreenshot ts=(TakesScreenshot) driver;
        File sourcefile=ts.getScreenshotAs(OutputType.FILE);
        File targetfile=new File("/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/selenium-veeva/screenshots/ss1.jpg");
        sourcefile.renameTo(targetfile);
        driver.quit();*/

        // featured screenshot
        /*WebElement featured=driver.findElement(By.xpath("//div[@id='HTML1']"));
        File sourcefile=featured.getScreenshotAs(OutputType.FILE);
        File targetfile=new File("/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/selenium-veeva/screenshots/feature.jpg");
        sourcefile.renameTo(targetfile);*/

        WebElement logo=driver.findElement(By.xpath("//h1[normalize-space()='Automation Testing Practice']"));
        File sourcefile=logo.getScreenshotAs(OutputType.FILE);
        File targetfile=new File("/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/selenium-veeva/screenshots/logo.jpg");
        sourcefile.renameTo(targetfile);
        driver.quit();
    }
}
