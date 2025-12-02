package Automation_Testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabOpen {

    public static void main(String[] args) {
        WebDriver d = new ChromeDriver();

        String p = d.getWindowHandle();
        d.get("https://www.google.com");
        d.manage().window().fullscreen();

        d.switchTo().newWindow(WindowType.TAB);
        String p1 = d.getWindowHandle();
        d.get("https://www.gmail.com");

        d.switchTo().newWindow(WindowType.TAB);
        String p2 = d.getWindowHandle();
        d.get("https://www.amazon.com");
        d.switchTo().window(p1);
        d.switchTo().window(p);

        d.switchTo().window(p2);
        // d.close();
    }

}
