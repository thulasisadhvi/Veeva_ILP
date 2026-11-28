package Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class staticTable {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println("number of rows : "+rows.size());

        List<WebElement> columns=driver.findElements(By.xpath("//table[@name='BookTable']//th"));
        System.out.println("number of rows : "+columns.size());
        //div[@id="HTML1"]//div[@class="widget-content"]//td[normalize-space()='Learn Selenium']

        //specific row column
        System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText());

        //all values
        for(int r=2; r<=rows.size();r++){
            for (int c=1;c<=columns.size();c++){
                System.out.print(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText()+"\t");
            }
            System.out.println();
        }

        for(int r=2; r<=rows.size();r++){
            String author=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
            if(author.equals("Mukesh")){
                String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
                System.out.println(bookname+"\t"+author);
            }
        }

        int total=0;
        for(int r=2; r<=rows.size();r++) {
            String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]//td[4]")).getText();
            total+=Integer.parseInt(price);
            System.out.println(price);
        }
        System.out.println("total price"+total);

        driver.quit();


    }
}
