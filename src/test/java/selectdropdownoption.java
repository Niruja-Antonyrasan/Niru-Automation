import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class selectdropdownoption {

@Test
   public void select() {
        // Launch browser
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://192.168.1.100:3000/");
        driver.manage().window().maximize();

        // Login
        driver.findElement(By.xpath("//input[@id='email']"))
              .sendKeys("nirujaantonyrasan28@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']"))
              .sendKeys("U7iOmN1nKU");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Navigate to Employee
        driver.findElement(By.xpath("//li[4]//button[1]//*[name()='svg']")).click();
        driver.findElement(By.xpath("//a[normalize-space()='Employee']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='Create Employee']")).click();

        // Open dropdown
        driver.findElement(By.xpath("//div[@id='departmentAccess_id_list']")).click();

        // Select first option from dropdown
        WebElement dropdownOption = driver.findElement(By.xpath("(//div[@class='ant-select-item ant-select-item-option'])[1]"));
        dropdownOption.click();

        System.out.println("Selected dropdown option: " + dropdownOption.getText());

        // Close browser
        driver.quit();
    }
}
