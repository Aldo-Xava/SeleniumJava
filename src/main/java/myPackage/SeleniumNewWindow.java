package myPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumNewWindow {
    public static void main (String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/");
        System.out.println(driver.getTitle());

        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.google.com");
        System.out.println(driver.getTitle());

        driver.manage().window().maximize();
        driver.manage().window().minimize();

        Thread.sleep(2000);
        driver.close();
        driver.quit();


    }
}
