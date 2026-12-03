package ChromeOptions;

import basics.FirstTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class EnableExtension {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();
        File file=new File("/Users/thulasisadhvichodapuneedi/Desktop/SelectorsHub-Chrome-Web-Store.crx");
        options.addExtensions(file);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://text-compare.com/");
        driver.quit();
    }
}
