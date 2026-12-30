package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObjects.checkOutPage;

public class checkOutSteps {
    checkOutPage co=new checkOutPage(Hooks.driver);
    @Then("user should see page url")
    public void user_should_see_page_url() {
        Assert.assertEquals(
                "https://www.saucedemo.com/checkout-step-one.html",
                co.getCurrentUrl()
        );
    }
    @Then("user should see First Name field")
    public void user_should_see_first_name_field() {
        Assert.assertTrue(co.isFirstNameDisplayed());
    }

    @Then("user should see Last Name field")
    public void user_should_see_last_name_field() {
        Assert.assertTrue(co.isLastNameDisplayed());
    }

    @Then("user should see Postal code field")
    public void user_should_see_postal_code_field() {
        Assert.assertTrue(co.isPostalCodeeDisplayed());
    }

    @Then("user should be able to click Continue")
    public void user_should_be_able_to_click_continue() {
        Assert.assertTrue(co.isContinueClickable());
    }

    @Then("user should be able to click Cancel")
    public void user_should_be_able_to_click_cancel() {
        Assert.assertTrue(co.isCancelClickable());
    }

    @When("user enters first name {string}")
    public void user_enters_first_name(String string) {
        co.insertFirstName(string);
    }

    @When("user enters last name {string}")
    public void user_enters_last_name(String string) {
        co.insertLastName(string);
    }

    @When("user enters postal code {string}")
    public void user_enters_postal_code(String string) {
        co.insertPostalCode(string);
    }

    @When("user clicks on continue")
    public void user_clicks_on_continue() {
        co.clickContinue();
    }

    @Then("user should see the error {string}")
    public void user_should_see_the_error(String string) {
        Assert.assertEquals(string,co.getError());
    }

    @When("user clicks on the cancel")
    public void user_clicks_on_the_cancel() {
        co.clickCancel();
    }


}
