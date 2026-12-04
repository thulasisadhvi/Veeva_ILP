import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class brokenLinks {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        List<WebElement> links=driver.findElements(By.tagName("a"));
        System.out.println(links.size());
        int num=0;
        for(WebElement ele:links){
            String hrefatt=ele.getAttribute("href");
            if(hrefatt==null||hrefatt.isEmpty()){
                System.out.println("cant proceed");
                continue;
            }
            try{
            URL url=new URL(hrefatt);//href string to link
            HttpURLConnection conn=(HttpURLConnection) url.openConnection();
            conn.connect();
            if(conn.getResponseCode()>=400){
                System.out.println("link is broken");
                num++;
            }
            else{
                System.out.println("link is not broken");
            }}

            catch (Exception e){

            }

        }
        System.out.print("no of broken links:"+num);
        driver.quit();
    }
}
