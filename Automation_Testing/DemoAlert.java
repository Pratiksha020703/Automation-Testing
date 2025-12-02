package Automation_Testing;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAlert {
    public static void main(String[] args) throws InterruptedException {
        WebDriver d = new ChromeDriver();
        d.get("https://demo.automationtesting.in/Alerts.html");
        WebElement w = d.findElement(By.xpath("//button[@onclick='alertbox()']"));
        w.click();
        Alert al = d.switchTo().alert();
        Thread.sleep(2000);
        System.out.println(al.getText());
        al.accept();
        WebElement w1 = d.findElement(By.xpath("//a[@href=\"#CancelTab\"]"));
        w1.click();
        WebElement w2 = d.findElement(By.xpath("//button[@onclick='confirmbox()']"));
        w2.click();
        Alert a2 = d.switchTo().alert();
        Thread.sleep(2000);
        System.out.println(a2.getText());
        a2.accept();
        w2.click();
        Thread.sleep(2000);
        System.out.println(a2.getText());
        a2.dismiss();
    }

}
