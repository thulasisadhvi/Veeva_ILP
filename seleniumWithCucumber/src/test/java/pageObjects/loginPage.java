package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {
    public  WebDriver driver;
    public loginPage(WebDriver driver){
        this.driver=driver;
    }
    By username=By.xpath("//input[@id=\"user-name\"]");
    By password=By.xpath("//input[@id=\"password\"]");
    By loginButton=By.xpath("//input[@id=\"login-button\"]");
//    By finder=By.xpath("//button[@id=\"react-burger-menu-btn\"]");
//    By logoutButton=By.xpath("//a[@id=\"logout_sidebar_link\"]");
    By error=By.xpath("//h3");

    public void setUsername(String user){
        driver.findElement(username).sendKeys(user);
    }
    public void setPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public void login(){
        driver.findElement(loginButton).click();
    }
    public String getError(){
        String errorMessage=driver.findElement(error).getText();
        return errorMessage.replace("Epic sadface: ","");
    }


}
