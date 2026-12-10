package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class basePage {
    WebDriver driver;

    public basePage(WebDriver driver){
        this.driver=driver;
    }
    public void enterKeys(WebElement ele,String txt){
        ele.sendKeys(txt);
    }
    public void click(WebElement ele){
        ele.click();
    }
    public String getText(WebElement ele){
        return ele.getText();
    }
}
