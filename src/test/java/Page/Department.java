package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Department extends BasePage{

	public Department(WebDriver driver) {
		super(driver);
	}

	By Department_button= By.xpath("//span[@class=\"anticon anticon-bank\"]");
	By createDepartment_button= By.xpath("//div[@class=\"space-y-4 w-full\"]//button");
	By departmentName=By.id("departmentName");
	By description=By.id("description");
	By submit_button=By.xpath("//button[@type=\"submit\"]");
	By close_button=By.xpath("//form//button[@type=\"button\"]");
	
	public void ClickDepartment()
	{
		driver.findElement(Department_button).click();
	}
	
	public void ClickCreateDepartment()
	{
		driver.findElement(createDepartment_button).click();
	}
	
	public void FillOREdit_Department(String Department,String Discription) {
		if (Department != null && !Department.isEmpty()) {
			WebElement fName = driver.findElement(departmentName);
			fName.clear();
			fName.sendKeys(Keys.CONTROL + "a");
			fName.sendKeys(Department);
		}
		if (Discription != null && !Discription.isEmpty()) {
			WebElement lName = driver.findElement(description);
			lName.clear();
			lName.sendKeys(Keys.CONTROL + "a");
			lName.sendKeys(Discription);
		}
	}
	
	public void Click_Submit()
	{
		driver.findElement(submit_button).click();
	}
	
}
