package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SrollingUtils {

	
	public static void ScrollBy(WebDriver driver, int xPixels, int yPixels)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(arguments[0],arguments[1];", xPixels, yPixels);
	}
	
	public static void ScrollToElement(WebDriver driver, By locator)
	{
		WebElement Element = driver.findElement(locator);
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", Element);
	}
	
	public static void ScrollBottomOfPage(WebDriver driver)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
	
}
