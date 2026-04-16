

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HMSProduct {

	
	@ Test 
	public void test()  {
		WebDriver driver;
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://147.93.179.153/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("netconet3@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123");
		driver.findElement(By.xpath("//span[normalize-space()='LOG IN']")).click();
		
		
		driver.findElement(By.xpath("//div[contains(text(),'THAVA HOTEL')]")).click();
		
		driver.findElement(By.xpath("//li[@title=\"Reserve Rooms\"]")).click();
		
		
		driver.findElement(By.id("searchForm_dateRange")).click();
		
		String targetday= "18";
		String targetmonth="Oct";
		String targetyear="2025";
		
		
		while (true) {
			String leftMonthYear = driver.findElement(By.xpath("//button[normalize-space()='Jul']")).getText();
		    String leftYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-year-btn'])[1]")).getText();
		    
		    String rightMonthYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-month-btn'])[2]")).getText();
		    String rightYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-year-btn'])[2]")).getText();
		   
		    if ((leftMonthYear.equals(targetmonth) && leftYear.equals(targetyear)) || 
		        (rightMonthYear.equals(targetmonth) && rightYear.equals(targetyear))) {
		        break;
		    }
		
		driver.findElement(By.xpath("//button[@class='ant-picker-header-next-btn']")).click();
		}
		
		
		//select all the dates for the month
        List<WebElement> days=driver.findElements(By.xpath(""));
        
        for(WebElement day: days)
        {
            if (day.getText().equals(targetday))
            {
                day.click();
                break;
            }
        }
		
//        String leftMonthYear = driver.findElement(By.xpath("//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-month-btn'])[1]")).getText();
//	    String leftYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-year-btn'])[1]")).getText();
//	    
//	    String rightMonthYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-month-btn'])[2]")).getText();
//	    String rightYear = driver.findElement(By.xpath("(//div[@class='ant-picker-panel-container']//div[@class='ant-picker-header']//button[@class='ant-picker-year-btn'])[2]")).getText();
//	   
//		System.out.println(leftMonthYear+leftYear+rightMonthYear+rightYear);
		
	
		}
		
		
		
	 
}


