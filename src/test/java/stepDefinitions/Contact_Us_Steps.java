package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjects.Base_PO;
import stepDefinitions.Base.Hooks;

import java.io.IOException;

import static driver.driverFactory.cleanUpDriver;
import static driver.driverFactory.getDriver;

public class Contact_Us_Steps extends Base_PO {
    private WebDriver driver = getDriver();

    public Contact_Us_Steps() throws IOException {
    }

    @Given("launch webdriver Page")
    public void launch_webdriver_page() throws InterruptedException, IOException {
        navigateTo_URL("https://www.webdriveruniversity.com/Contact-Us/contactus.html");


    }
    @When("user enters a unique name")
    public void user_enters_a_unique_name() throws IOException {
     //   driver.findElement(By.name("first_name")).sendKeys("Kavita");
        sendKeys(By.name("first_name"),"Kavita");

    }
    @And("user enters a last name")
    public void user_enters_a_last_name() {
        driver.findElement(By.name("last_name")).sendKeys("Rautela");
    }
    @And("user enters an emailAddress")
    public void user_enters_an_email_address() {
        driver.findElement(By.name("email")).sendKeys("kavi.005jan@gmail.com");
    }
    @And("user enters a comment")
    public void user_enters_a_comment() {
        driver.findElement(By.name("message")).sendKeys("This is the comment section");
    }
    @And("user clicks submitButton")
    public void user_clicks_submit_button() throws InterruptedException {
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        Thread.sleep(500);
    }
    @Then("user validates a successful message")
    public void user_validates_a_successful_message() {
        String str = driver.findElement(By.xpath("//div[@id='contact_reply']/h1")).getText();

        System.out.println("Success message " + str);

        Assert.assertEquals(str, "Thank You for your Message!");
    }

//Second scenario stepts
        @When("user enters a name {word}")
        public void user_enters_a_name(String firstName)
        {
            driver.findElement(By.name("first_name")).sendKeys(firstName);
        }
        @And("user enters a last name {word}")
        public void user_enters_a_last_name(String lastName)
        {
            driver.findElement(By.name("last_name")).sendKeys(lastName);
        }
        @And("user enters an emailAddress {word}")
        public void user_enters_an_email_address(String email)
        {
            driver.findElement(By.name("email")).sendKeys(email);

        }
        @And("user enters a comment {string}")
        public void user_enters_a_comment(String comment)
        {

            driver.findElement(By.name("message")).sendKeys(comment);
        }

    }


