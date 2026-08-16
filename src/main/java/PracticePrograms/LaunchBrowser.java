package PracticePrograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.navigate().to("https://www.gmail.com");

  //      driver.close();

        driver.navigate().back();
 //       driver.navigate().forward();
        driver.navigate().refresh();

        Thread.sleep(500);
     //   driver.quit();

    }
}
