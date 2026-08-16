package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageObjects.Base_PO;
import pageObjects.Login_PO;
import stepDefinitions.Base.Hooks;

import java.io.IOException;
import java.time.Duration;

import static driver.driverFactory.getDriver;

public class LoginPage extends Base_PO {

    private WebDriver driver = getDriver();

    private Login_PO login_po;


    public LoginPage(Login_PO login_po) throws IOException {
        this.login_po = login_po;

    }


    @Given("user launches WebDriver page")
    public void user_launches_web_driver_page() throws InterruptedException, IOException {
      login_po.navigateTo_WebDriverUniversity_Login_Page();


    }

    @And("user clicks on loginPortal link")
    public void user_clicks_on_login_portal_link() throws InterruptedException {
        WebElement element = driver.findElement(By.id("login-portal"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        Thread.sleep(1000);
    }

    @And("user enter valid LoginID {word}")
    public void user_enter_valid_login_id(String username) {

        String ParentWindow = driver.getWindowHandle();

        for(String window: driver.getWindowHandles())
        {
            if(!window.equals(ParentWindow))
            {
                driver.switchTo().window(window);
                break;
            }
        }

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
    }

    @And("user enter valid password {word}")
    public void user_enter_valid_password(String password) {

         driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("user clicks Button")
    public void user_clicks_button() throws InterruptedException {

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(1000);
    }

    @Then("user validates loginMessage success")
    public void user_validates_login_message_success() throws InterruptedException {

        Alert alert = driver.switchTo().alert();

       String successMessage = alert.getText();

        Assert.assertEquals(successMessage,"validation succeeded");

    /*   if(successMessage.equals("validation succeeded"))
       {
           System.out.println("login is successful");
       }
       else
       {
           System.out.println("login is fail");
       }

     */
    }
    @Then("user validates invalid loginMessage fail")
    public void user_validates_invalid_login_message_fail()
    {
        Alert alert = driver.switchTo().alert();

        String successMessage = alert.getText();

        Assert.assertEquals(successMessage,"validation failed");
    }


    @Then("user validates messg {}")
    public void user_validates_messg(String msg)
    {

        Alert alert = driver.switchTo().alert();

        String successMessage = alert.getText();

        Assert.assertEquals(successMessage,msg);

    }

}
