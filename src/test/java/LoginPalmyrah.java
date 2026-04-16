
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPalmyrah {

	@Test
	public void test() {

		WebDriver driver;
		
		driver = new ChromeDriver();
		driver.get("https://test.serendipityretreats.com/auth/login/user");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("daranadarasa@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("dara@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		WebElement palmyrah = driver.findElement(By.xpath("//div[@class='sc-lnPyaJ gJxUCt']"));
		palmyrah.click();
		
		WebElement hotel_pal=driver.findElement(By.xpath("//div[@class='sc-dExYaf lhnUgS']"));
		hotel_pal.click();
		
		driver.findElement(By.xpath("//li[@title='Reserve Rooms']")).click();

		driver.findElement(By.id("searchForm_dateRange")).click();
		
		driver.findElement(By.xpath("//td[@title='2025-07-22']")).click();
		
		driver.findElement(By.xpath("//td[@title='2025-07-25']")).click();
		
	
//		String targetday="";
//		
//		String targetmonth="";
//		
//		String targetyear="";
//	        
//
//	        //click calendar 
//	        driver.findElement(By.xpath("")).click();
//
//	        //select the target year and month
//	        while (true) {
//
//	            driver = new ChromeDriver();
//	            String current_Month = driver.findElement(By.xpath("")).getText();
//	            String current_Year = driver.findElement(By.xpath("")).getText();
//
//	            if (current_Month.equals(targetmonth) & current_Year.equals(targetyear)) {
//	                break;
//	            }
//	            
//	            //click next arrow
//	            driver.findElement(By.xpath("")).click();
//
//	        }
//	        
//	        //select all the dates for the month
//	        List<WebElement> days=driver.findElements(By.xpath(""));
//	        
//	        for(WebElement day: days)
//	        {
//	            if (day.getText().equals(targetday))
//	            {
//	                day.click();
//	                break;
//	            }
//	        }
	        
	        

	    }
		
		
	
		
		
		
		// driver.quit();
		
	}



