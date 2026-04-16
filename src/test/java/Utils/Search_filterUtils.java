package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Search_filterUtils {

	
	public static void filterData(WebDriver driver,String fieldName,String placeholder,String searchObject,String action)
	{
		driver.findElement(By.xpath("//span[normalize-space()='"+fieldName+"']//..//span[@role='button']")).click();
		driver.findElement(By.xpath("//input[@placeholder='"+ placeholder +"']")).sendKeys(searchObject);
		driver.findElement(By.xpath("//input[@placeholder='"+ placeholder +"']//..//button[normalize-space()='"+action+"']")).click();
	}
	
	public static void resetData(WebDriver driver,String fieldName,String placeholder)
	{
		driver.findElement(By.xpath("//span[normalize-space()='"+fieldName+"']//..//span[@role='button']")).click();
		driver.findElement(By.xpath("//input[@placeholder='"+ placeholder +"']//..//button[normalize-space()='Reset']")).click();
	}
		
	
	
	
	
	
	
}
