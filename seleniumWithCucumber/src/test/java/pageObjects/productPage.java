package pageObjects;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static java.util.Collections.reverseOrder;
import static java.util.Collections.sort;


public class productPage {
    WebDriver driver;
    WebDriverWait wait;
    public productPage(WebDriver driver){
        this.driver=driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By username=By.xpath("//input[@id=\"user-name\"]");
    By password=By.xpath("//input[@id=\"password\"]");
    By loginButton=By.xpath("//input[@id=\"login-button\"]");
//    By groupImages=By.xpath("//img[@class=\"inventory_item_img\"]");
//    By groupProducts=By.xpath("//div[@class=\"inventory_item\"]");
    By groupProductNames=By.xpath("//div[@class=\"inventory_item_name \"]");
    By getGroupProductPrices=By.xpath("//div[@class=\"inventory_item_price\"]");
    By header=By.xpath("//span[@class=\"title\"]");
    By filter=By.xpath("//select[@class=\"product_sort_container\"]");
    By desc=By.xpath("//div[contains(@class,'inventory_details_desc')]");
    By price=By.xpath("//div[contains(@class,'inventory_details_price')]");
    By nameProduct=By.xpath("//div[contains(@class,'inventory_details_name')]");
    By backTo=By.xpath("//button[@name=\"back-to-products\"]");

    public void login(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys("standard_user");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys("secret_sauce");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).click();
    }
    public String getHeader(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(header)).getText();
    }
    public String getUrl(){
        return driver.getCurrentUrl();
    }
    public List<String> allProductsNames(){
        List<WebElement> products=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(groupProductNames));
        List<String>names=new ArrayList<>();
        for(WebElement el : products){
            names.add(el.getText());
        }
        return names;
    }
    public int allProducts(){
        return allProductsNames().size();
    }
    public boolean allProductsPrices(){
        List<WebElement> productPrices= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getGroupProductPrices));
        for(WebElement el:productPrices){
            String price=el.getText().trim();
            if(price.isEmpty()){
                return false;
            }
        }
        return true;
    }
    public  List<String> getProductPrices(){
        List<WebElement> productPrices= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(getGroupProductPrices));
        List<String>prices=new ArrayList<>();
        for(WebElement el : productPrices){
            prices.add(el.getText());
        }
        return prices;
    }
    public boolean allProductsImages(){
        List<String>names=allProductsNames();
        for(String name:names){
            By imgLocator=By.xpath("//img[@alt='"+name+"']");
            WebElement img = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(imgLocator)
            );
            if(!img.isDisplayed()){
                return false;
            }
        }
        return true;
    }
    public void selectBy(String value){
        Select options=new Select(wait.until((ExpectedConditions.visibilityOfElementLocated(filter))));
        options.selectByVisibleText(value);
    }
    public void selectByProductName(String name){
        String ProductName=name.trim();
        By productLink=By.xpath("//a[@aria-label='View details for "+ProductName+"']");
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
    }
    public boolean isDetailsDisplayed(String expectedName){
        String actualName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameProduct)
        ).getText();

        By img = By.xpath("//img[@alt='" + expectedName.trim() + "']");

        return actualName.equals(expectedName)
                && wait.until(ExpectedConditions.visibilityOfElementLocated(desc)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(img)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(price)).isDisplayed();

    }
    public void backToProducts(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(backTo)).click();
    }
    public boolean isValidOrder(String option){
        if ("Name (A to Z)".equals(option)){
            List<String>actual=allProductsNames();
            List<String> expected=new ArrayList<>(actual);
            sort(expected);
            return actual.equals(expected);
        }
        else if ("Name (Z to A)".equals(option)){
            List<String>actual=allProductsNames();
            List<String> expected=new ArrayList<>(actual);
            expected.sort(reverseOrder());
            return actual.equals(expected);
        }
        else if ("Price (low to high)".equals(option)){
            List<Double>actual=parsePrices(getProductPrices());
            List<Double> expected=new ArrayList<>(actual);
            sort(expected);
            return actual.equals(expected);
        }
        else if ("Price (high to low)".equals(option)){
            List<Double>actual=parsePrices(getProductPrices());
            List<Double> expected=new ArrayList<>(actual);
            expected.sort(reverseOrder());
            return actual.equals(expected);
        }
        return false;

    }
    public List<Double> parsePrices(List<String> rawPrices) {
        List<Double> prices = new ArrayList<>(rawPrices.size());
        for (String price : rawPrices) {
            prices.add(Double.parseDouble(price.replace("$", "").trim()));
        }
        return prices;
    }


}
