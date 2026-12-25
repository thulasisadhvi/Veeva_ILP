package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeOptions;
import pageObjects.loginPage;

import java.time.Duration;
import java.util.Map;

public class LoginSteps {
    loginPage la;
    WebDriver driver;
    @Given("user open login page of sauce demo")
    public void user_open_login_page_of_sauce_demo() {
        driver = Hooks.driver;
        la=new loginPage(driver);
        driver.get("https://www.saucedemo.com/");
    }
    @When("user enter username {string}")
    public void user_enter_username(String user) {
        la.setUsername(user);
    }
    @When("user enter password {string}")
    public void user_enter_password(String pass) {
        la.setPassword(pass);
    }
    @When("user click on the login button")
    public void user_click_on_the_login_button() {
        la.login();
    }
    @Then("user should successfully login")
    public void user_should_successfully_login() {
        String current=driver.getCurrentUrl();
        Assert.assertEquals("https://www.saucedemo.com/inventory.html",current);
    }
    @Then("user should see the error message {string}")
    public void user_should_see_the_error_message (String expected){
        Assert.assertEquals(expected,la.getError());
    }

}
