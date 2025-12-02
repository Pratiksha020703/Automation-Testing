package Automation_Testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Headless {
    public static void main(String[] args) {
        ChromeOptions c = new ChromeOptions();
        // FirefoxOptions f= new FirefoxOptions();
        c.addArguments("incognito");
        WebDriver d = new ChromeDriver(c);
        // WebDriver d=new FirefoxDriver(f);
        d.get("https://www.amazon.com");
        System.out.println(d.getTitle());
    }

    // //In Chrome
    // public static void main(String[] args) {
    // ChromeOptions c = new ChromeOptions();
    // // FirefoxOptions f= new FirefoxOptions();
    // c.addArguments("Headless");
    // WebDriver d = new ChromeDriver(c);
    // // WebDriver d=new FirefoxDriver(f);
    // d.get("https://www.amazon.com");
    // System.out.println(d.getTitle());
    // }
    // // In FireFox
    // public static void main(String[] args) {
    // // ChromeOptions c= new ChromeOptions();
    // FirefoxOptions f = new FirefoxOptions();
    // // c.addArguments("--Headless");
    // // WebDriver d=new ChromeDriver(c);
    // WebDriver d = new FirefoxDriver(f);
    // d.get("https://www.amazon.com");
    // System.out.println(d.getTitle());
    // }

}
