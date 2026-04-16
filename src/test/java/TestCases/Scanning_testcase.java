package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;

import BaseTest.BaseTest_Mobile;

public class Scanning_testcase extends BaseTest_Mobile{
	
	
	public void testFormFillingFromQRCode() {

		// Simulate QR scan by opening the URL directly

		String qrScannedUrl = "https://your-vms-website.com/form"; // You get this from QR
		driver.get(qrScannedUrl);

		// Fill form

		driver.findElement(By.id("visitor_name")).sendKeys("John Doe");

		driver.findElement(By.id("visitor_company")).sendKeys("OpenAI");

		driver.findElement(By.id("submit_btn")).click();

		// Validate

		Assert.assertTrue(driver.getPageSource().contains("Thank you") ||

				driver.getTitle().contains("Confirmation"));

	}


}
