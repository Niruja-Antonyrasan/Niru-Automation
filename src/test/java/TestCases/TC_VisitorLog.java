package TestCases;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.VisitorLog_Page;
import Utils.DropdownUtils;
import Utils.ExcelDataHelper;
import Utils.File_uploadUtils;
import Utils.Search_filterUtils;
import Utils.SrollingUtils;
import Utils.Table_Utils;
import Utils.Validation_GettingUtils;

@Listeners(Utils.ExtentReportManager.class)
public class TC_VisitorLog extends BaseTest_Web{

	@Test
	public void TC_VP_001() throws IOException
	{
		loginmethod_user();
		VisitorLog_Page VP=new VisitorLog_Page(driver);
		VP.Click_Visitorlog_BN();
		VP.Click_Create_Visitor();
		ExcelDataHelper.loadExcel("Visitor");
		String FirstName=ExcelDataHelper.getField("TC-VL-001", "FirstName");
		String LastName=ExcelDataHelper.getField("TC-VL-001", "LastName");
		String Email=ExcelDataHelper.getField("TC-VL-001", "Email");
		String ContactNumber=ExcelDataHelper.getField("TC-VL-001", "ContactNumber");
		String PurposeDetails=ExcelDataHelper.getField("TC-VL-001", "PurposeDetails");
		VP.FillOREdit_visitor(FirstName, LastName, Email, ContactNumber, PurposeDetails);
		File_uploadUtils.FileUpload(driver, By.xpath("//input[@type=\"file\"]"), "C:\\Users\\HP\\eclipse-workspace\\VMS_project\\Test_Data\\test.png");
		DropdownUtils.clickAndSelectFromDropdown(driver, By.xpath("//div[@class=\"ant-select-selection-overflow\"]"), By.xpath("//div[@class=\"ant-select-item-option-content\"]"), "FINANCE");
		VP.Click_Submit_bn();
		System.out.println(Validation_GettingUtils.ValidationMessage(driver));
	}
	
	@Test
	public void TC_VP_002() throws IOException//defect in the system
	{
		loginmethod_user();
		VisitorLog_Page VP=new VisitorLog_Page(driver);
		VP.Click_Visitorlog_BN();
		SrollingUtils.ScrollToElement(driver, By.xpath("//th[text()='Actions']"));
		Table_Utils.EditCellValue(driver, 2);
		ExcelDataHelper.loadExcel("Visitor");
		String LastName=ExcelDataHelper.getField("TC_VP_002", "LastName");
		VP.FillOREdit_visitor("", LastName, "", "", "");
		VP.Click_Submit_bn();
		System.out.println(Validation_GettingUtils.ValidationMessage(driver));
	}
	
	
	@Test
	public void TC_VP_003() throws InterruptedException
	{
		loginmethod_user();
		VisitorLog_Page VP=new VisitorLog_Page(driver);
		VP.Click_Visitorlog_BN();
		Search_filterUtils.filterData(driver, "Visitor", "Search firstName", "jrft", "Search");
		Search_filterUtils.resetData(driver,"Visitor","Search firstName");
		Thread.sleep(2000);
	}
	
}
