package myPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SeleniumWindows {
    public static void main(String[] args) throws InterruptedException {
        // Initiate Chrome driver
        ChromeDriver driver = new ChromeDriver();
        // Open url with get
        driver.get("https://the-internet.herokuapp.com/windows");
        // Get title
        String title = driver.getTitle();
        System.out.println(title);

        //Open new window
        driver.findElement(By.xpath("//a[text()='Click Here']")).click();

        //Store main windows handle
        String mainWindow = driver.getWindowHandle();

        // Create a list to insert all windows
        Set<String> allWindows = driver.getWindowHandles();

        for (String window: allWindows){
            driver.switchTo().window(window);
            System.out.println(driver.getTitle());
            System.out.println(window);
            if (mainWindow.equals(window)){
                System.out.println("    Same");
            }
        }

        Thread.sleep(2000);

        // Quit driver
        driver.quit();


    }
}
