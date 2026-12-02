package KeyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class keyboard {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://text-compare.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement firstBox = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("inputText1"))
        );
        firstBox.sendKeys("welcome sadhvii");
        Actions act=new Actions(driver);
        act.keyDown(Keys.COMMAND).sendKeys("A").keyUp(Keys.COMMAND).perform();
        act.keyDown(Keys.COMMAND).sendKeys("C").keyUp(Keys.COMMAND).perform();
        act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
        act.keyDown(Keys.COMMAND).sendKeys("V").keyUp(Keys.COMMAND).perform();
        Thread.sleep(2000);
        driver.quit();

    }
}
