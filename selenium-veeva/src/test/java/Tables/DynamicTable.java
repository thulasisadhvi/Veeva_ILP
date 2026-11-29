package Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DynamicTable {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
        Thread.sleep(3000);
        String text=driver.findElement(By.xpath("//div[@id='example_info']")).getText();
        System.out.println(text);
        int perpage = Integer.parseInt(
                text.substring(text.indexOf("to ") + 3, text.indexOf(" of"))
        );
        int totalEntries = Integer.parseInt(
                text.substring(text.indexOf("of ") + 3, text.indexOf(" entries"))
        );
        int pages = (int) Math.ceil((double) totalEntries / perpage);
        System.out.println(pages);
        for (int p=1;p<=pages;p++){
            if(p>1){
                driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]")).click();
                Thread.sleep(3000);
            }
            int rows=driver.findElements(By.xpath("//table[@id='example']//tr")).size();
            for(int i=1;i<=rows;i++){
                String studentName=driver.findElement(By.xpath("//table[@id='example']//tr["+i+"]//td[1]")).getText();
                String Gender=driver.findElement(By.xpath("//table[@id='example']//tr["+i+"]//td[2]")).getText();
                String ClassLevel=driver.findElement(By.xpath("//table[@id='example']//tr["+i+"]//td[3]")).getText();
                String HomeState=driver.findElement(By.xpath("//table[@id='example']//tr["+i+"]//td[4]")).getText();
                String Major=driver.findElement(By.xpath("//table[@id='example']//tr["+i+"]//td[5]")).getText();
                System.out.print(studentName+"\t"+Gender+"\t"+ClassLevel+"\t"+HomeState+"\t"+Major);
                System.out.println();
            }
        }

        driver.quit();
    }
}
