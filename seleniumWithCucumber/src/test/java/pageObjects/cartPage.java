package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class cartPage {
    WebDriver driver;
    WebDriverWait wait;
    public cartPage(WebDriver driver){
        this.driver=driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By username=By.xpath("//input[@id=\"user-name\"]");
    By password=By.xpath("//input[@id=\"password\"]");
    By loginButton=By.xpath("//input[@id=\"login-button\"]");
    By cartButton=By.xpath("//a[@class=\"shopping_cart_link\"]");
    By cartBadge=By.xpath("//span[@class=\"shopping_cart_badge\"]");
    //By header=By.xpath("//span[@class=\"title\"]");
    By cartItems = By.className("cart_list");
    By checkout=By.xpath("//button[@name=\"checkout\"]");
    By continueShop=By.xpath("//button[@name=\"continue-shopping\"]");


    public void login(String Username,String Password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(Username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(Password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).click();

    }
    public void navigateToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }
    public boolean isCartDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartButton)).isDisplayed();
    }
    public void addToCart(String product){
        String productName=product.toLowerCase().replace(" ","-");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='add-to-cart-"+productName+"']"))).click();
    }

    public String getBadgeCount() {
        String count=wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
        return count;

    }
    public boolean isCartContents(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems)).isDisplayed();
    }
    public boolean isNameDisplayed(String name){
        By product=By.xpath("//div[@class='cart_item'][.//div[normalize-space()='" + name + "']]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(product)).isDisplayed();
    }

    public boolean isDescDisplayed(String name) {
        By locator = By.xpath(
                "//div[@class='cart_item'][.//div[normalize-space()='" + name + "']]"
                        + "//div[@class='inventory_item_desc']"
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
    }

    public boolean isPriceDisplayed(String name) {
        By locator = By.xpath(
                "//div[@class='cart_item'][.//div[normalize-space()='" + name + "']]"
                        + "//div[@class='inventory_item_price']"
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
    }

    public String isQuantity(String name) {
        By locator = By.xpath(
                "//div[@class='cart_item'][.//div[normalize-space()='" + name + "']]"
                        + "//div[@class='cart_quantity']"
        );
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    public boolean isRemoveDisplayed(String name){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='remove-"+name.toLowerCase().replace(" ","-")+"']"))).isDisplayed();
    }
    public void Remove(String name){
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='remove-"+name.toLowerCase().replace(" ","-")+"']"))).click();
    }
    public void ClickCheckOut(){
        wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();
    }
    public void ContinueShopping(){
        wait.until(ExpectedConditions.elementToBeClickable(continueShop)).click();
    }
    public boolean isEmpty(){
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class=\"cart_item\"]")));
    }

    public boolean isDetailsDisplayed(List<String> products){
        boolean isit=true;
        for(String product:products){
            isit=isNameDisplayed(product)&&isDescDisplayed(product)&&isPriceDisplayed(product);
            if(!isit){
                return false;
            }
        }
        return true;
    }
    public boolean isProductAbsent(String name) {
        By locator = By.xpath(
                "//div[@class='cart_item']//div[@class='inventory_item_name' and normalize-space()='" + name + "']"
        );
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }


}
