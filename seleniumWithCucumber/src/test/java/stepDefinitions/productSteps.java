package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.productPage;

import java.util.List;

public class productSteps {
    productPage pa;
    WebDriver driver;
    @Given("user login with username  and password")
    public void user_login_with_username_and_password() {
        driver = Hooks.driver;
        pa=new productPage(driver);
        driver.get("https://www.saucedemo.com/");
        pa.login();
    }
    @Then("user should see products page")
    public void user_should_see_products_page() {
        Assert.assertEquals("Products",pa.getHeader());
    }

    @Then("user should directed to inventory url")
    public void user_should_directed_to_inventory_url() {
        Assert.assertEquals("https://www.saucedemo.com/inventory.html",pa.getUrl());
    }

    @Then("user should see the heading {string}")
    public void user_should_see_the_heading(String headerText) {
        Assert.assertEquals(headerText,pa.getHeader());
    }
    @Then("user should see all the six products")
    public void user_should_see_all_the_six_products() {
        Assert.assertEquals(6,pa.allProducts());
    }
    @Then("user should see all the six products names")
    public void user_should_see_all_the_six_products_names() {
        List<String> expectedNames = List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"
        );
        List<String> actual=pa.allProductsNames();
        Assert.assertEquals(expectedNames,actual);
    }
    @Then("user should see all the six products prices")
    public void user_should_see_all_the_six_products_prices() {
        Assert.assertTrue( pa.allProductsPrices());
    }

    @Then("user should see all the six products images")
    public void user_should_see_all_the_six_products_images() {
        Assert.assertTrue( pa.allProductsImages());
    }
    @When("user clicks on the {string} product")
    public void user_clicks_on_the_product(String string) {
        pa.selectByProductName(string);
    }
    @Then("user should see {string} product details")
    public void user_should_see_product_details(String string) {
        Assert.assertTrue(pa.isDetailsDisplayed(string));
    }
    @When("user clicks on the filter {string}")
    public void user_clicks_on_the_filter(String string) {
        pa.selectBy(string);
    }
    @Then("user should see products in {string} order")
    public void user_should_see_products_in_order(String string) {
        Assert.assertTrue(pa.isValidOrder(string));
    }
}
