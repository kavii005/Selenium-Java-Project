package stepDefinitions.Base;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.sql.Timestamp;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

import static driver.driverFactory.cleanUpDriver;
import static driver.driverFactory.getDriver;

public class Hooks {
    public WebDriver driver;

    @Before
    public void setup() throws IOException {
        getDriver();
    }

    @AfterStep
    public void captureExceptionImage(Scenario scenario) throws IOException {
        if(scenario.isFailed())
        {
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            String timeMilliseconds = Long.toString(timestamp.getTime());
            byte[] screenshot = ((TakesScreenshot) getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", timeMilliseconds);
        }
    }

    @After
    public void tearDown()
    {
        cleanUpDriver();
    }
}
