package myPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;


public class SeleniumCheckboxes {
    public static void main(String[] args) throws InterruptedException{
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));

        for(WebElement checkbox: checkboxes){
            checkbox.click();
            //System.out.println(checkbox.getAttribute("checked"));
            if (checkbox.isSelected()){
                System.out.println("Checked");}
            else{
                System.out.println("NOT Checked");
            }
        }

        Thread.sleep(2000);
        driver.quit();

    }
}
