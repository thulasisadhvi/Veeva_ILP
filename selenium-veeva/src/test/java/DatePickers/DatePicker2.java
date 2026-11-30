package DatePickers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePicker2 {
    static void selectFutureDate(WebDriver driver, String year, String month, String day) throws InterruptedException {
        while (true) {
            String currMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currMonth.equals(month) && currYear.equals(year)) {
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
        }

        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
        for (WebElement date : allDates) {
            if (date.getText().equals(day)) {
                date.click();
                break;
            }
        }
        Thread.sleep(2000);
    }

    static void selectPreviousDate(WebDriver driver, String year, String month, String day) throws InterruptedException {
        while (true) {
            String currMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currMonth.equals(month) && currYear.equals(year)) {
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
        }
        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
        for (WebElement date : allDates) {
            if (date.getText().equals(day)) {
                date.click();
                break;
            }
        }
        Thread.sleep(2000);
    }

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
        WebElement element = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(element);

        driver.findElement(By.id("datepicker")).click();

        //selectFutureDate(driver, "2027", "January", "1");
        selectPreviousDate(driver,"2024","January","1");
        driver.switchTo().defaultContent();
        driver.quit();

    }
}
