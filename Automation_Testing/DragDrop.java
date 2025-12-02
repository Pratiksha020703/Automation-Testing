package Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {
    public static void main(String[] args) {
        WebDriver d = new ChromeDriver();
        d.get("https://demo.automationtesting.in/Static.html");
        WebElement w = d.findElement(By.xpath("//img[@id='angular']"));
        WebElement w1 = d.findElement(By.xpath("//div[@id='droparea']"));
        Actions a = new Actions(d);
        a.dragAndDrop(w, w1).build().perform();

    }

}
