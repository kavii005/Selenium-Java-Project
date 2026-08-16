package SeleniumPreparation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Day4FileUpload {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");
        driver.findElement(By.id("file-upload")).sendKeys("D:\\kavi\\FileToUpload\\myFirstJavaProgram.class");
        driver.findElement(By.id("file-submit")).click();
        String str = driver.findElement(By.xpath("//h3[text()='File Uploaded!']")).getText();

        Assert.assertEquals(str,"File Uploaded!");

        System.out.println("File is uploaded");

        driver.quit();

    }
}
