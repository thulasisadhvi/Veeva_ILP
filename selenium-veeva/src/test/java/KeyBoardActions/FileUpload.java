package KeyBoardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUpload {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
//        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("/Users/thulasisadhvichodapuneedi/Desktop/docs/23A91A4414_THULASISADHVI.pdf");
//        if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("23A91A4414_THULASISADHVI.pdf")){
//            System.out.println("uploaded crct file");
//        }
//        else{
//            System.out.println("uploaded incrct file");
//        }
        String file1="/Users/thulasisadhvichodapuneedi/Desktop/docs/5.pdf";
        String file2="/Users/thulasisadhvichodapuneedi/Desktop/docs/23A91A4414_THULASISADHVI.pdf";
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
        int num=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
        if(num==2){
            System.out.println("uploaded crct files");
        }
        else{
           System.out.println("uploaded incrct files");
      }
        System.out.println(driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText());
        System.out.println(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText());

        if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("5.pdf")
                && driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("23A91A4414_THULASISADHVI.pdf")){
            System.out.println("File names matching..");
        }
        else{
            System.out.println("File names are not matching..");
        }
        driver.quit();

    }
}
