package Automation_Testing;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v140.filesystem.model.File;

import com.google.common.io.Files;

public class Taks_SS {
    public static void main(String[] args) throws IOException {
        WebDriver d = new ChromeDriver();
        d.get("https://demo.automationtesting.in/Static.html");
        java.io.File sc = ((TakesScreenshot) d).getScreenshotAs(OutputType.FILE);
        Files.copy(sc, new File("D:\\25_SDM\\try\\scr.png"));
    }
}
