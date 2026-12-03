package ChromeOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomationMessage {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches",new String[]{"enable-automation"});
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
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
