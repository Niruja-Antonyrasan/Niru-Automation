package Utils;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropdownUtils {

	public static void clickAndSelectFromDropdown(WebDriver driver, By dropdownTrigger, By dropdownOptionsLocator,String valueToSelect) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		//wait.until(ExpectedConditions.elementToBeClickable(dropdownTrigger)).click();
		driver.findElement(dropdownTrigger).click();

		List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dropdownOptionsLocator));//visibilityOfAllElementsLocatedBy

		for (WebElement option : options) {
			if (option.getText().trim().equalsIgnoreCase(valueToSelect)) {
				option.click();
				return;
			}
		}
		
		throw new NoSuchElementException("Value '" + valueToSelect + "' not found in dropdown.");
	}

	public static void selectvalue(WebDriver driver,By dropdownTrigger,String valueToSelect)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(dropdownTrigger).click();
		WebElement ele=driver.findElement(By.xpath("//div[@title='"+valueToSelect+"']"));
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
	}
	
}
