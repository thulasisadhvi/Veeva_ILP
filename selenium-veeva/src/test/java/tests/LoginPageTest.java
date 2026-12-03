package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginPage;

public class LoginPageTest {

    public static void main(String[] args) throws InterruptedException {

        // Open Browser
        WebDriver driver = new ChromeDriver();

        Thread.sleep(3000);

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // Create LoginPage object
        LoginPage lp = new LoginPage(driver);

        // Enter Username
        lp.enterUsername("standard_user");

        // Enter Password
        lp.enterPassword("secret_sauce");

        // Click Login
        lp.clickLogin();

        Thread.sleep(3000);

        System.out.println("Login Successful");

        // Close Browser
        driver.quit();
    }
}
