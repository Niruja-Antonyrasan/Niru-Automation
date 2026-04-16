package Utils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Date_PickerUtils {

	public static void selectDate(WebDriver driver,String targetday,String targetmonth, String targetyear) {
		

		//click calendar 
		driver.findElement(By.xpath("//div[@class='ant-picker-input']")).click();

		//select the target year and month
		while (true) {

			String current_Month = driver.findElement(By.xpath("//button[@class='ant-picker-month-btn']")).getText();
			String current_Year = driver.findElement(By.xpath("//button[@class='ant-picker-year-btn']")).getText();

			if (current_Month.equals(targetmonth) && current_Year.equals(targetyear)) {
				break;
			}
			
			//get all the dates for the month
			List<WebElement> days=driver.findElements(By.xpath("//div[@class='ant-picker-cell-inner']"));
			
			for(WebElement day: days)
			{
				if (day.getText().equals(targetday))
				{
					day.click();
					break;
				}
			}
			//click next arrow
			driver.findElement(By.xpath("//span[@class='ant-picker-next-icon']")).click();

		}
	
	}
	
	public static void select_month(WebDriver driver,String targetmonth,String targetyear)
	{
		driver.findElement(By.xpath("//div[@class='ant-picker-input']")).click();
		while (true) {

			String current_Year = driver.findElement(By.xpath("//button[@class='ant-picker-year-btn']")).getText();

			if (current_Year.equals(targetyear)) {
				return;
			}
			
			List<WebElement> months=driver.findElements(By.xpath("//div[@class='ant-picker-cell-inner']"));
			
			for(WebElement month: months)
			{
				if (month.getText().equals(targetmonth))
				{
					month.click();
					break;
				}
			}
		}
		
	}
	
	
	public static void selectTime(WebDriver driver, By timeInput, String hour, String minute, String second) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Step 1: Open the time picker
	    wait.until(ExpectedConditions.elementToBeClickable(timeInput));
	    

	    // Step 2: Select Hour
	    WebElement hourOption =driver.findElement(By.xpath("//li[@class='ant-picker-time-panel-cell' and @data-value='"+ hour + "']//div"));
	    JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", hourOption);
		hourOption.click();

	    // Step 3: Select Minute
	    WebElement minuteOption = driver.findElement(By.xpath("//li[@class='ant-picker-time-panel-cell' and @data-value='"+ minute + "']//div"));
		js.executeScript("arguments[0].scrollIntoView();", minuteOption);
		minuteOption.click();

		
	    // Step 4: Select Second
	    WebElement secondOption = driver.findElement(
	            By.xpath("//li[@class='ant-picker-time-panel-cell' and @data-value='"+ second + "']//div"));
	    js.executeScript("arguments[0].scrollIntoView();", secondOption);
	    secondOption.click();

	    // Step 5: Click OK
	    WebElement okButton = driver.findElement(By.xpath("//button[normalize-space()='OK']"));
	    okButton.click();
	}

	
	
	public static void select_year(WebDriver driver,String targetyear)
	{
		driver.findElement(By.xpath("//div[@class='ant-picker-input']")).click();
		List<WebElement> years=driver.findElements(By.xpath("//div[@class='ant-picker-cell-inner']"));
		for(WebElement year: years)
		{
			if (year.getText().equals(targetyear))
			{
				year.click();
				break;
			}
		}
	}
	
	
	
	
	public static void select_single_date(WebDriver driver,By locator)
	{
		LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = currentDate.format(formatter);
		driver.findElement(locator).sendKeys(formattedDate);
		driver.findElement(locator).sendKeys(Keys.ENTER);		
	}

	public static void selectCustomDateTime(WebDriver driver, By dateInput, String dateTime) {
        setDateTime(driver, dateInput, dateTime);
    }
	

	public static void selectCurrentDateTime(WebDriver driver, By dateInput) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(dateInput));

        // Format current date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String now = LocalDateTime.now().format(formatter);
        setDateTime(driver, dateInput, now);
    }
	
	public static void setDateTime(WebDriver driver, By dateInput, String dateTime) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(dateInput));

        input.click();
        input.sendKeys(Keys.CONTROL + "a");  
        input.sendKeys(Keys.DELETE);
        input.sendKeys(dateTime);            
        input.sendKeys(Keys.ENTER);          
    }
	
	
	
	
	
	
}
