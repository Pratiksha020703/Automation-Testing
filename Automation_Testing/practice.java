package Automation_Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class practice {
    public static void main(String[] args) {
        WebDriver d = new ChromeDriver();
        d.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        d.manage().window().fullscreen();
        WebElement w = d.findElement(By.id("name"));
        WebElement w1 = d.findElement(By.id("email"));
        WebElement w2 = d.findElement(By.xpath("//input[@id='email']//following::input[3]"));
        WebElement w3 = d.findElement(By.id("mobile"));
        WebElement w4 = d.findElement(By.xpath("//input[@id='dob']"));
        WebElement w5 = d.findElement(By.id("subjects"));
        WebElement w6 = d.findElement(By.xpath("//input[@id='name']//following::input[9]"));
        d.findElement(By.name("picture"))
                .sendKeys("C:\\Users\\Pratiksha Mahajan\\OneDrive\\Pictures\\133954057225814571.jpg");
        WebElement w7 = d.findElement(By.xpath("//textarea[@placeholder='Currend Address']"));
        WebElement w8 = d.findElement(By.xpath("//select[@id='state']"));
        WebElement w9 = d.findElement(By.xpath("//select[@id='city']"));
        WebElement w10 = d.findElement(By.xpath("//a[@href=\"login.php\"]"));
        w.click();
        w.sendKeys("ABC");
        w1.sendKeys("abc@gmail.com");
        w2.click();
        w3.sendKeys("9569986908");
        w4.sendKeys("1-1-2025");
        w5.sendKeys("PGDAC");
        w6.click();
        w7.click();
        w7.sendKeys("PQR");
        System.out.println(w8.getText());
        Select sr = new Select(w8);
        sr.selectByIndex(2);
        Select sr1 = new Select(w9);
        sr1.selectByIndex(2);
        w10.click();
    }

}
