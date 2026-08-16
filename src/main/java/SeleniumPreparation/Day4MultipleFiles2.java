package SeleniumPreparation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4MultipleFiles2 {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/?utm_source=chatgpt.com");
        driver.findElement(By.id("multipleFilesInput")).sendKeys("D:\\kavi\\FileToUpload\\myFirstJavaProgram.class\n" +
                "D:\\kavi\\FileToUpload\\houseExpense.txt");

        driver.findElement(By.xpath("//form[@id='multipleFilesForm']/child::button")).click();
        System.out.println("multiple files uploaded 123");

        driver.close();

    }
}
