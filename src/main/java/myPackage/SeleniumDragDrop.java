package myPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SeleniumDragDrop {
    public static void main (String[] args) throws InterruptedException{

        WebDriver driver =  new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        System.out.println(driver.getTitle());

        Actions myActions = new Actions(driver);

        WebElement boxA = driver.findElement(By.id("column-a"));
        WebElement boxB = driver.findElement(By.id("column-b"));
        Thread.sleep(2000);

        myActions.dragAndDrop(boxA,boxB).perform();

        System.out.println(boxA.getText());

        Thread.sleep(2000);

        driver.quit();




    }
}
