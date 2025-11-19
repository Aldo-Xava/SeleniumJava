package myPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumChallengingDom {
    public static void main (String[] args){
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/challenging_dom");


        System.out.println(driver.getTitle());

        driver.findElement(By.className("button")).click();

        System.out.println(driver.findElement(By.className("button")).getText());

        driver.quit();

    }
}
