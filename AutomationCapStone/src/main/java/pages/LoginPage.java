package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public LoginPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private final By username=By.xpath("//input[@id='user-name']");
    private final By password=By.xpath("//input[@id='password']");
    private final By login_button=By.xpath("//input[@id='login-button']");
    private final By error_place= By.xpath("//div[contains(@class, 'error-message-container')]");

    public void setUsername(String user){
        driver.findElement(username).sendKeys(user);
    }

    public void setPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin(){
        driver.findElement(login_button).click();
    }
    public String getErrorMessage(){
            return wait.until(ExpectedConditions.visibilityOfElementLocated(error_place)).getText();

    }


}
