package SeleniumPreparation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class BrowserOptionDay1 {

    public static void main(String args[]) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
   //     options.addArguments("--start-maximized"); // 1. This is to maximize the browser window
   //     Map<String, Object> prefs = new HashMap<>();
      //  prefs.put("profile.default_content_setting_values.notifications", 2);
        //options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");
       options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.google.com");

        System.out.println("Title of page " +driver.getTitle());
        Thread.sleep(500);
        driver.quit();

    }
}
