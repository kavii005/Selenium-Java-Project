package SeleniumPreparation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day4MultipleFiles {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://blueimp.github.io/jQuery-File-Upload/?utm_source=chatgpt.com");

        driver.findElement(By.xpath("//input[@type='file']")).sendKeys("D:\\kavi\\FileToUpload\\myFirstJavaProgram.class\n"+
                "D:\\kavi\\FileToUpload\\houseExpense.txt");

        System.out.println("Multiple files uploaded");

        Thread.sleep(1000);

        driver.close();
    }
}
