package myPackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SeleniumAlerts {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        String title = driver.getTitle();
        System.out.println(title);
        String mainWindowHandle = driver.getWindowHandle();
        //CLick on JS alert
        driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        System.out.println(alertText);
        alert.accept();

        //Set<String> windowHandles = driver.getWindowHandles();
        driver.switchTo().window(mainWindowHandle);
        driver.navigate().to("https://www.google.com");

        Thread.sleep(2000);
        driver.close();
    }
}
