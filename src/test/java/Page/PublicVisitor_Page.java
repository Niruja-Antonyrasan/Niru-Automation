package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class PublicVisitor_Page extends BasePage{

	public PublicVisitor_Page(WebDriver driver) {
		super(driver);
	}

	By Visitorlog_BN = By.xpath("//span[@aria-label='solution']");
	By Create_Visitor = By.xpath("//div[@class=\"flex flex-row justify-end items-center \"]//button");
	By FirstName = By.id("firstName");
	By LastName = By.id("lastName");
	By Email = By.id("email");
	By ContactNumber = By.id("contactNumber");
	By NIC=By.id("nic");
	By PurposeDetails = By.id("purposeDetails");
	By CreateAppointment_Bn = By.xpath("//button[@type=\"submit\"]");
	
	
	public void Navigate_visitorpage()
	{
		driver.get("http://192.168.1.100:3001/sampath%20bank/org/1/visiter-register");
	}
	
	
	public void FillOREdit_visitor(String firstname, String lastname, String email, String contactNumber, String nic,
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
		if (nic != null && !nic.isEmpty()) {
			WebElement CN = driver.findElement(NIC);
			CN.clear();
			CN.sendKeys(nic);
		}
		if (purposeDetails != null && !purposeDetails.isEmpty()) {
			WebElement PD = driver.findElement(PurposeDetails);
			PD.clear();
			PD.sendKeys(purposeDetails);
		}
	}

	public void Click_CreateAppointment_bn() {
		driver.findElement(CreateAppointment_Bn).click();
	}
	
	
	
}
