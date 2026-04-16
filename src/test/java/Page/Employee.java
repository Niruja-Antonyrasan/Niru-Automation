package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Employee extends BasePage{

	public Employee(WebDriver driver) {
		super(driver);
		
	}

	By Employee_Bn1= By.xpath("//button//span[@class=\"menu-item-text\"]");
	By Employee_Bn2= By.xpath("//a[text()=\"Employee\"]");
	By CreateEmployee_Bn= By.xpath("//button[text()=\"Create Employee\"]");
	By firstName=By.id("firstName");
	By lastName=By.id("lastName");
	By Email=By.id("email");
	By ContactNumber=By.id("contactNumber");
	By HireDate=By.id("hireDate");
	By Address=By.id("address");
	By Department=By.id("department_id");
	By DepartmentsAccess=By.xpath("//div[@class='ant-select-selection-overflow']");
	By UploadPhoto=By.xpath("//input[@id=\"profileImage\"]");
	By submit_Bn=By.xpath("//span[normalize-space()='Submit']");
	By Close_Bn=By.xpath("//span[normalize-space()='Close']");
	
	
	public void clickEmployeeDropdown()
	{
		driver.findElement(Employee_Bn1).click();
	}
	
	public void clickEmployee()
	{
		driver.findElement(Employee_Bn2).click();
	}
	
	public void clickCreateEmployee_Bn()
	{
		driver.findElement(CreateEmployee_Bn).click();
	}
	
	public void FillOREdit_Employee(String firstname, String lastname, String email, String contactNumber) {
		if (firstname != null && !firstname.isEmpty()) {
			WebElement fName = driver.findElement(firstName);
			fName.clear();
			fName.sendKeys(Keys.CONTROL + "a");
			fName.sendKeys(firstname);
		}
		if (lastname != null && !lastname.isEmpty()) {
			WebElement lName = driver.findElement(lastName);
			lName.clear();
			lName.sendKeys(Keys.CONTROL + "a");
			lName.sendKeys(lastname);
		}
		if (email != null && !email.isEmpty()) {
			WebElement mail = driver.findElement(Email);
			mail.clear();
			mail.sendKeys(email);
		}
		if (contactNumber != null && !contactNumber.isEmpty()) {
			WebElement CN = driver.findElement(ContactNumber);
			CN.clear();
			CN.sendKeys(Keys.CONTROL + "a");
			CN.sendKeys(contactNumber);
		}
	}
	
	public void Clicksubmit_Bn()
	{
		driver.findElement(submit_Bn).click();
	}
	
	public void ClickClose_Bn()
	{
		driver.findElement(Close_Bn).click();
	}
	
}
