package ChromeOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {
    public static void main(String [] args) throws InterruptedException {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--headless=new");

        WebDriver driver=new ChromeDriver(options);

        driver.get("https://www.gst.gov.in/");

        String act_title= driver.getTitle();

        if(act_title.equals("Goods & Services Tax (GST) | Home")){
            System.out.print("test case passed");
        }
        else{
            System.out.print("test case failed");
        }

        driver.quit();


    }
}
