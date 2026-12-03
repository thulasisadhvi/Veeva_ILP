package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter Username
    public void enterUsername(String user) throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(username).sendKeys(user);
    }

    // Enter Password
    public void enterPassword(String pass) throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(password).sendKeys(pass);
    }

    // Click Login Button
    public void clickLogin() throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(loginButton).click();
    }
}

