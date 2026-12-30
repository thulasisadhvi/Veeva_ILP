package stepDefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonSteps {

    @Then("user should see the heading {string}")
    public void user_should_see_the_heading(String headerText) {

        String actualHeader = new WebDriverWait(
                Hooks.driver, Duration.ofSeconds(10)
        ).until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")
                )
        ).getText();

        Assert.assertEquals(headerText, actualHeader);
    }
}