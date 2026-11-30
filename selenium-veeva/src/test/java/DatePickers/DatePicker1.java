package DatePickers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePicker1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");

        //method 1:sendkeys
        WebElement element= driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(element);
//      driver.findElement(By.id("datepicker")).sendKeys("2/2/2026");
//      Thread.sleep(5000);

        //method 2:date picker
        String year="2027";
        String month="January";
        String day="23";
        driver.findElement(By.id("datepicker")).click();

        //select month and year

        while(true){
            String currMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if(currMonth.equals(month) && currYear.equals(year)){
                break;
            }
            if(Integer.parseInt(year)>Integer.parseInt(currYear)){
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();}
            else{
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
            }
        }
        Thread.sleep(2000);

        //driver.findElement(By.xpath("//a[normalize-space()="+day+"]")).click();
//        for(int i=1;i<=5;i++){
//            for(int j=1;j<=7;j++){
//                String currDate=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr["+i+"]//td["+j+"]")).getText();
//                if(currDate.equals(day)){
//                    driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr["+i+"]//td["+j+"]")).click();
//                }
//            }
//        }
        List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
        for(WebElement date:allDates){
            if(date.getText().equals(day)){
                date.click();
                break;
            }
        }
        Thread.sleep(2000);


        driver.switchTo().defaultContent();
        driver.quit();
    }
}
