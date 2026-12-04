import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ShadowDOM {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://dev.automationtesting.in/shadow-dom");

        // inside single shadow
        SearchContext shadow=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        Thread.sleep(2000);
        shadow.findElement(By.cssSelector("#shadow-element"));

        //inside 2 nested shadow
        SearchContext shadow0=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        Thread.sleep(2000);
        SearchContext shadow1=shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
        Thread.sleep(2000);
        shadow1.findElement(By.cssSelector("#nested-shadow-element"));

        //This Element is inside 3 nested shadow DOM.
        SearchContext shadow00=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        Thread.sleep(2000);
        SearchContext shadow01=shadow00.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
        Thread.sleep(2000);
        SearchContext shadow02=shadow01.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
        Thread.sleep(2000);
        shadow02.findElement(By.cssSelector("#multi-nested-shadow-element"));

        driver.quit();
        //selector hub will give code to the shadow dom elements but no xpath only cssSelector

    }
}
