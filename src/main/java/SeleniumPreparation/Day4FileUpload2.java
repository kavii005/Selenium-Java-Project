package SeleniumPreparation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4FileUpload2 {
    public static void main(String args[])
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/upload-download");

        driver.findElement(By.id("uploadFile")).sendKeys("D:\\kavi\\FileToUpload\\myFirstJavaProgram.class");

        System.out.println("File upload is success");

        driver.close();
    }
}
