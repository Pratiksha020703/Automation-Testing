package Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoAction {
    public static void main(String[] args) {
        WebDriver d = new ChromeDriver();
        d.get("https://accounts.saucelabs.com/am/XUI/#login");
        System.out.println(d.getTitle());
        WebElement w = d.findElement(By.id("idToken1"));
        Actions a = new Actions(d);
        a.moveToElement(w).contextClick().build().perform();
        w.sendKeys("abc");
        a.doubleClick(w).build().perform();

    }

}
