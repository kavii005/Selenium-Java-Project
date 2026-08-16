package SeleniumPreparation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Day1 {
    public static void main(String args[])
    {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.google.com");
        System.out.println("First Title : " +driver.getTitle());


        driver.get("https:///www.gmail.com");
        System.out.println("Second Title " + driver.getTitle());


        driver.get("https://www.amazon.in");
        System.out.println("Third Title " +driver.getTitle());

        driver.quit();
    }
}
