package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Designation_Page extends BasePage {

	public Designation_Page(WebDriver driver) {
		super(driver);
	}

	By Employee_Bn1 = By.xpath("//button//span[@class=\"menu-item-text\"]");
	By Designation_button = By.xpath("//a[text()=\"Designation \"]");
	By createDesignation_button = By.xpath("//button[text()=\"Create Designation\"]");
	By DesignationName = By.id("designation_name");
	By Description = By.id("description");
	By submit_button = By.xpath("//button[@type=\"submit\"]");
	By close_button = By.xpath("//form//button[@type=\"button\"]");

	public void clickEmployeeDropdown() {
		driver.findElement(Employee_Bn1).click();
	}

	public void clickDesignationBN() {
		driver.findElement(Designation_button).click();
	}

	public void clickCreateDesignationBN() {
		driver.findElement(createDesignation_button).click();
	}

	public void FillOREdit_Designation(String designationname, String description) {
		if (designationname != null && !designationname.isEmpty()) {
			WebElement dName = driver.findElement(DesignationName);
			dName.clear();
			dName.sendKeys(Keys.CONTROL + "a");
			dName.sendKeys(designationname);
		}
		if (description != null && !description.isEmpty()) {
			WebElement des = driver.findElement(Description);
			des.clear();
			des.sendKeys(Keys.CONTROL + "a");
			des.sendKeys(description);
		}
	}

	public void ClickCreate_Bn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(submit_button)).click();
	}

	public void ClickClose_Bn() {
		driver.findElement(close_button).click();
	}

}
