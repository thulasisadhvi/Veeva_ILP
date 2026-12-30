package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pageObjects.cartPage;

import java.util.List;

public class cartSteps {
    WebDriver driver;
    cartPage cp;
    @Given("user login with username {string} and password {string}")
    public void user_login_with_username_and_password(String string, String string2) {
        driver=Hooks.driver;
        this.cp=new cartPage(driver);
        driver.get("https://www.saucedemo.com/");
        cp.login(string,string2);
    }

    @Then("user should see the cart icon")
    public void user_should_see_the_cart_icon() {
        Assert.assertTrue(cp.isCartDisplayed());
    }

    @When("user adds the product {string} to the cart")
    public void user_adds_the_product_to_the_cart(String string) {
        cp.addToCart(string);
    }


    @Then("cart badge should display {string}")
    public void cart_badge_should_display(String string) {
        Assert.assertEquals(string,cp.getBadgeCount());
    }

    @Then("user should be directed to the cart page")
    public void user_should_be_directed_to_the_cart_page() {
        Assert.assertEquals("https://www.saucedemo.com/cart.html",driver.getCurrentUrl());
    }

    @When("user navigates to the cart page")
    public void user_navigates_to_the_cart_page() {
        cp.navigateToCart();
    }

    @Then("user should see the cart contents")
    public void user_should_see_the_cart_contents() {
        Assert.assertTrue(cp.isCartContents());
    }

    @Then("user should see the product name {string}")
    public void user_should_see_the_product_name(String string) {
        Assert.assertTrue(cp.isNameDisplayed(string));
    }

    @Then("user should see the correct product description for {string}")
    public void user_should_see_the_correct_product_description_for(String string) {
        Assert.assertTrue(cp.isDescDisplayed(string));
    }

    @Then("user should see the correct product price for {string}")
    public void user_should_see_the_correct_product_price_for(String string) {
        Assert.assertTrue(cp.isPriceDisplayed(string));
    }

    @Then("user should see the correct product quantity {string}")
    public void user_should_see_the_correct_product_quantity(String name) {
        Assert.assertEquals("1",cp.isQuantity(name));
    }

    @When("user adds the following products to the cart")
    public void user_adds_the_following_products_to_the_cart(DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);

        for (String product : products) {
            cp.addToCart(product);
        }
    }
    @Then("the cart should contain {string} items")
    public void the_cart_should_contain_items(String string) {
        Assert.assertEquals(string,cp.getBadgeCount());
    }

    @Then("user should see the remove icon of {string}")
    public void user_should_see_the_remove_icon_of(String string) {
       Assert.assertTrue(cp.isRemoveDisplayed(string));
    }

    @When("user removes the product {string}")
    public void user_removes_the_product(String string) {
        cp.Remove(string);
    }

    @Then("product {string} should not be displayed in the cart")
    public void product_should_not_be_displayed_in_the_cart(String string) {
        Assert.assertTrue(cp.isProductAbsent(string));
    }

    @Then("cart should be empty")
    public void cart_should_be_empty() {
        Assert.assertTrue(cp.isEmpty());
    }

    @When("user clicks on the continue shopping button")
    public void user_clicks_on_the_continue_shopping_button() {
        cp.ContinueShopping();
    }

    @Then("user should see the products page")
    public void user_should_see_the_products_page() {
        Assert.assertEquals("https://www.saucedemo.com/inventory.html",driver.getCurrentUrl());
    }


    @When("user clicks on Checkout")
    public void user_clicks_on_checkout() {
        cp.ClickCheckOut();
    }
    @Then("each product should display its correct name, description and price")
    public void each_product_should_display_its_correct_name_description_and_price(DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);//if it has header header also will be considered as value
        Assert.assertTrue(cp.isDetailsDisplayed(products));
    }

}
