package TestCases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Organization_Page;
import Utils.Date_PickerUtils;
import Utils.ExcelDataHelper;
import Utils.ExcelUtils2D;
import Utils.SrollingUtils;
import Utils.Validation_GettingUtils;

@Listeners(Utils.ExtentReportManager.class)
public class TC_Organization extends BaseTest_Web {


//	@DataProvider(name = "organizationdata")
//	public Object[][] provideExcelData() throws IOException {
//	    String path = System.getProperty("user.dir") + "/Test_Data/TestData.xlsx";
//	    return ExcelUtils2D.getSheetData(path, "Sheet2");
//	}


	
	@Test()
	public void form_filling() throws IOException {
		loginmethod_admin();
		Organization_Page fill_form = new Organization_Page(driver);
		fill_form.click_CreateOrganization();
		By CN = By.id("contactNumber");
		waitForElement(CN);
		ExcelDataHelper.loadExcel("Organization");
		String Organizationname=ExcelDataHelper.getField("TC-ORG-001", "Organizationname");
		String firstname=ExcelDataHelper.getField("TC-ORG-001", "Admin First Name");
		String lastname=ExcelDataHelper.getField("TC-ORG-001", "Admin Last Name");
		String email=ExcelDataHelper.getField("TC-ORG-001", "Email");
		String contactNumber=ExcelDataHelper.getField("TC-ORG-001", "Contact Number");
		String address=ExcelDataHelper.getField("TC-ORG-001", "Address");
		fill_form.fillingform(Organizationname, firstname, lastname, email, contactNumber, address);
		fill_form.imageupload();
		SrollingUtils.ScrollToElement(driver, By.xpath("//button[@type=\"submit\"]"));
		fill_form.clicksubmit();
		System.out.println(Validation_GettingUtils.ValidationMessage(driver));
	}

}
