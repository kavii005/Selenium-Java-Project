package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;

public class driverFactory {
    private static ThreadLocal<WebDriver> webDriver = new ThreadLocal<WebDriver>();

    public static WebDriver getDriver() throws IOException {
        if(webDriver.get() == null)
        {
            webDriver.set(createDriver());
        }
        return webDriver.get();
    }

    private static WebDriver createDriver() throws IOException {
        WebDriver driver = null;



        switch (getBrowsewerType()){
            case "chrome" -> {
                driver = new ChromeDriver();
                break;
            }
            case "edge" ->{
                driver = new EdgeDriver();
                break;
            }
        }
        driver.manage().window().maximize();
        return driver;

    }
    private static String getBrowsewerType() throws IOException {
        String browserType =null;

        Properties properties = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "/src/main/java/properties/config.properties");
        properties.load(file);
        browserType = properties.getProperty("browser").toLowerCase().trim();
        return browserType;

    }
    public static void cleanUpDriver()
    {
        webDriver.get().quit();
        webDriver.remove();
    }

}
