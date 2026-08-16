package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.IOException;

public class Login_PO extends Base_PO {

    private @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameField;


    public Login_PO() throws IOException {
        super();
    }

    public void navigateTo_WebDriverUniversity_Login_Page() throws IOException {
        navigateTo_URL("https://www.webdriveruniversity.com/");
    }

    public void setUsernameField(String username) throws IOException {
        sendKeys(usernameField,username);
    }

}
