package DatePickers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

public class DataPicker3 {
    // User-defined function for converting a month from String to Month
    static Month convertMonth(String month) {
        HashMap<String, Month> monthMap = new HashMap<>();

        monthMap.put("January", Month.JANUARY);
        monthMap.put("February", Month.FEBRUARY);
        monthMap.put("March", Month.MARCH);
        monthMap.put("April", Month.APRIL);
        monthMap.put("May", Month.MAY);
        monthMap.put("June", Month.JUNE);
        monthMap.put("July", Month.JULY);
        monthMap.put("August", Month.AUGUST);
        monthMap.put("September", Month.SEPTEMBER);
        monthMap.put("October", Month.OCTOBER);
        monthMap.put("November", Month.NOVEMBER);
        monthMap.put("December", Month.DECEMBER);

        Month vmonth = monthMap.get(month);

        if (vmonth == null) {
            System.out.println("Invalid Month...");
        }

        return vmonth;
    }
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://web-locators-static-site-qa.vercel.app/Calendar");
        driver.findElement(By.xpath("//div[@class='Calendar_section1']//button[@aria-label='Choose date']")).click();
        Thread.sleep(2000);


        String year="2027";
        String month="January";
        String day="23";
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class=\"MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeSmall css-1wjkg3\"]")).click();
        System.out.println("hello");
        List<WebElement> options=driver.findElements(By.xpath("//button[@type='button' and @class='PrivatePickersYear-yearButton css-m1gykc']"));
        for(WebElement op:options){
            if(op.getText().equals(year)){
                op.click();
                break;
            }
        }
        Thread.sleep(2000);

        //month selection
        while (true) {
            Thread.sleep(2000);
            String DisplayMonth = driver.findElement(By.xpath("(//div[@aria-live='polite'])[1]")).getText();
            System.out.println(DisplayMonth);

            //convert month and Displaymonth into a month objs
            Month CurrMonth = convertMonth(DisplayMonth);
            Month RequiredMonth = convertMonth(month);
            int result=RequiredMonth.compareTo(CurrMonth);
            //0 month equal
            //<0 past
            //>0 future
            if(result<0){
                driver.findElement(By.xpath("//button[@title='Previous month']")).click();
            }
            else if(result>0){
                driver.findElement(By.xpath("//button[@title='Next month']")).click();
            }
            else{
                break;
            }
        }
        Thread.sleep(2000);
        // date picker
        for(int r=1;r<=6;r++){
            for(int c=1;c<=7;c++){
                WebElement element=driver.findElement(By.xpath("//div[@role=\"row\"]["+r+"]//div[@role=\"cell\"]["+c+"]"));
                if(element.getText().equals(day)){
                    element.click();
                    break ;
                }
            }
        }
        Thread.sleep(2000);
        driver.quit();

    }
}
