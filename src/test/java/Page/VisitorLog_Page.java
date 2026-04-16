package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VisitorLog_Page extends BasePage {

	public VisitorLog_Page(WebDriver driver) {
		super(driver);
	}

	By Visitorlog_BN = By.xpath("//span[@aria-label='solution']");
	By Create_Visitor = By.xpath("//div[@class=\"flex flex-row justify-end items-center \"]//button");
	By FirstName = By.id("firstName");
	By LastName = By.id("lastName");
	By Email = By.id("email");
	By ContactNumber = By.id("contactNumber");
	By PurposeDetails = By.id("purposeDetails");
	By Fileupload = By.xpath("//input[@type=\"file\"]");
	By Submit_Bn = By.xpath("//button[@type=\"submit\"]");

	public void Click_Visitorlog_BN() {
		driver.findElement(Visitorlog_BN).click();
	}

	public void Click_Create_Visitor() {
		driver.findElement(Create_Visitor).click();
	}

	public void FillOREdit_visitor(String firstname, String lastname, String email, String contactNumber,
			String purposeDetails) {
		if (firstname != null && !firstname.isEmpty()) {
			WebElement fName = driver.findElement(FirstName);
			fName.clear();
			fName.sendKeys(Keys.CONTROL + "a");
			fName.sendKeys(firstname);
		}
		if (lastname != null && !lastname.isEmpty()) {
			WebElement lName = driver.findElement(LastName);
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
			CN.sendKeys(contactNumber);
		}
		if (purposeDetails != null && !purposeDetails.isEmpty()) {
			WebElement PD = driver.findElement(PurposeDetails);
			PD.clear();
			PD.sendKeys(purposeDetails);
		}
	}

	public void Click_Submit_bn() {
		driver.findElement(Submit_Bn).click();
	}
}
