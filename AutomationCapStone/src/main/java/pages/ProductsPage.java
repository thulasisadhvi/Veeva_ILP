package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    //button[@id='add-to-cart-sauce-labs-backpack']/preceding-sibling::div
    private final By pageTitle = By.cssSelector("span.title");
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By itemNames = By.cssSelector(".inventory_item_name");
    private final By itemPrices = By.cssSelector(".inventory_item_price");
    private final By sortDropdown = By.cssSelector("select.product_sort_container");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector("a.shopping_cart_link");
    //private final By badge=By.xpath("//span[@class='shopping_cart_badge']");
    private final By desc=By.cssSelector(".inventory_item_desc");
    private final By back=By.xpath("//button[@id='back-to-products']");
    private final By dropdown=By.xpath("//select[@aria-label='Sort products']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText().trim();
    }

    public int getProductCount() {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        return items.size();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public boolean isCartClickable() {
        WebElement cart = wait.until(ExpectedConditions.visibilityOfElementLocated(cartLink));
        return cart.isDisplayed() && cart.isEnabled();
    }

    public List<String> getProductNames() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemNames));
        List<String> names = new ArrayList<>(products.size());
        for (WebElement ele : products) {
            names.add(ele.getText().trim());
        }
        return names;
    }

    public boolean areAddToCartButtonsEnabled() {
        List<String> names = getProductNames();
        for (String s : names) {
            String slug = s.toLowerCase().replace(" ", "-");
            By addButton = By.id("add-to-cart-" + slug);
            WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(addButton));
            if (!button.isEnabled()) {
                return false;
            }
        }
        return true;
    }

    public String getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) {
            return "";
        }
        return badges.get(0).getText();
    }

    public boolean imagesDisplayed() {
        List<String> names = getProductNames();
        for (String name : names) {
            By imgLocator = By.xpath("//img[@alt='" + name + "']");
            WebElement img = wait.until(ExpectedConditions.presenceOfElementLocated(imgLocator));
            if (!img.isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    public boolean areDescriptionDisplayed() {
        List<WebElement> descriptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(desc));
        if (descriptions.isEmpty()) {
            return false;
        }
        for (int i = 0; i < descriptions.size(); i++) {
            String des = descriptions.get(i).getText().trim();
            if (des.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void backToProductPage() {
        wait.until(ExpectedConditions.elementToBeClickable(back)).click();
    }

    public void openProductByName(String productName) {
        String target = productName.trim();
        By productLink = By.xpath("//a[@aria-label='View details for " + target + "']");
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
    }

    public void addProductToCartByName(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        By addButton = By.id("add-to-cart-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void removeProductFromCartByName(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        By removeButton = By.id("remove-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    public void selectOptionDropDown(String text) {
        WebElement drop = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        Select sortSelect = new Select(drop);
        sortSelect.selectByVisibleText(text);
    }
    public boolean isInventoryPageDisplayed(){
        return driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
    }

    public List<String> getProductPrices(){
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrices));
        List<String> prices = new ArrayList<>(products.size());
        for (WebElement ele : products) {
            prices.add(ele.getText().trim());
        }
        return prices;
    }
    public boolean isProductDetailsDisplayed() {
        By detailsDesc = By.xpath("//div[contains(@class,'inventory_details_desc')]");
        By detailsPrice = By.xpath("//div[contains(@class,'inventory_details_price')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailsDesc)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(detailsPrice)).isDisplayed();
    }
    public String getProductName() {
        By detailsName = By.xpath("//div[contains(@class,'inventory_details_name')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailsName)).getText().trim();
    }
    public String getProductPrice(String name){
        openProductByName(name);
        By detailsPrice = By.xpath("//div[@class='inventory_details_price']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailsPrice)).getText().trim();
    }

    public String getDetailsProductPrice(){
        By detailsPrice = By.xpath("//div[@class='inventory_details_price']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailsPrice)).getText().trim();
    }



}
