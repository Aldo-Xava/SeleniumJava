package myPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class SeleniumPracticeLinks {
    public static void main (String[]args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println(driver.getTitle());
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.className("wikipedia-search-input")).sendKeys("Selenium");
        driver.findElement(By.className("wikipedia-search-button")).click();


        List<WebElement> links = driver.findElements(By.id("wikipedia-search-result-link"));

        for (WebElement link: links){
            System.out.println(link.getText());
        }
        driver.quit();



    }
}
