package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class checkOutPage {
    WebDriver driver;
    WebDriverWait wait;
    public checkOutPage(WebDriver driver){
        this.driver=driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By Firstname =By.xpath("//input[@id=\"first-name\"]");
    By Lastname=By.xpath("//input[@id=\"last-name\"]");
    By postalCode=By.xpath("//input[@id=\"postal-code\"]");
    By Continue=By.xpath("//input[@id=\"continue\"]");
    By cancel=By.xpath("//button[@id=\"cancel\"]");
    By errorField=By.xpath("//h3");

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
    public boolean isFirstNameDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(Firstname)).isDisplayed();
    }
    public boolean isLastNameDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(Lastname)).isDisplayed();
    }
    public boolean isPostalCodeeDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode)).isDisplayed();
    }
    public boolean isContinueClickable(){
        return wait.until(ExpectedConditions.elementToBeClickable(Continue)).isEnabled();
    }
    public boolean isCancelClickable(){
        return wait.until(ExpectedConditions.elementToBeClickable(cancel)).isEnabled();
    }
    public void insertFirstName(String input){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Firstname)).sendKeys(input);
    }
    public void insertLastName(String input){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Lastname)).sendKeys(input);
    }
    public void insertPostalCode(String input){
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode)).sendKeys(input);
    }
    public void clickContinue(){
        wait.until(ExpectedConditions.elementToBeClickable(Continue)).click();
    }
    public void clickCancel(){
        wait.until(ExpectedConditions.elementToBeClickable(cancel)).click();
    }
    public String getError(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorField)).getText();
    }
}
