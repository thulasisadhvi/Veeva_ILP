package KeyBoardActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsandWindows {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.opencart.com/");

        driver.switchTo().newWindow(WindowType.TAB);//->new tab
      //  driver.switchTo().newWindow(WindowType.WINDOW);->new window
        driver.get("https://www.diffchecker.com/text-compare/");

        // Continue interacting with the new tab here.
         driver.quit();
    }
}