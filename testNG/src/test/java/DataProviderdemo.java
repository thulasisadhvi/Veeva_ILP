import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderdemo {
    WebDriver driver;
    @BeforeClass
    void setup(){
        driver= new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test(dataProvider = "dp")
    void testLogin(String email,String password) throws InterruptedException {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        WebElement emailField = driver.findElement(By.xpath("//input[@id='input-email']"));
        WebElement passwordField = driver.findElement(By.xpath("//input[@id='input-password']"));
        emailField.clear();
        emailField.sendKeys(email);
        passwordField.clear();
        passwordField.sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(2000);
        boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
        if(status==true){
            driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
            Assert.assertTrue(true);
        }
        else{
            Assert.fail();
        }
    }
    @AfterClass
    void tearDown(){
        driver.close();
    }
    @DataProvider(name = "dp")
    Object[][] loginData(){
        Object data[][]={
                {"abc@gmail.com","test123"},
                {"xyz@gmail.com","test012"},
                {"thulasichodapuneedi@gmail.com","Sadhvi@2006"},
                {"ert@gmail.com","DDD@12"}
        };
        return data;
    }


}
