package TestCases;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.PublicVisitor_Page;
import Utils.Date_PickerUtils;
import Utils.DropdownUtils;
import Utils.ExcelDataGettingForTestcaseID;
import Utils.File_uploadUtils;
import Utils.Validation_GettingUtils;

public class TC_PublicVisitor extends BaseTest_Web{

	
	public void CreatePublicVisitor(String TestcaseID) throws IOException
	{
		PublicVisitor_Page VP=new PublicVisitor_Page(driver);
		VP.Navigate_visitorpage();
		File_uploadUtils.FileUpload(driver, By.xpath("//input[@type='file']"), "C:\\Users\\HP\\eclipse-workspace\\VMS_project\\Test_Data\\test.png");
		ExcelDataGettingForTestcaseID.loadExcel("Employee");
		List<String> Data=ExcelDataGettingForTestcaseID.getRowData(TestcaseID);
		VP.FillOREdit_visitor(Data.get(0), Data.get(1), Data.get(2), Data.get(3), Data.get(4), Data.get(5));
		DropdownUtils.selectvalue(driver, By.id("department_id"),"FINANCE");
		Date_PickerUtils.selectDate(driver, "5", "Nov", "2025");
		Date_PickerUtils.selectTime(driver, By.xpath("//div[@class='ant-picker-content']"), "12", "8", "7");
		VP.Click_CreateAppointment_bn();
		String validation=Validation_GettingUtils.ValidationMessage(driver);
		Assert.assertEquals(validation, "Appointment created successfully!");
	}
	
	@Test(groups = {"reportflow","notificationflow"})
	public void TC_VP_001() throws IOException
	{
		CreatePublicVisitor("TC-VP-001");
	}
	
	@Test(dependsOnMethods = "TC_VP_001")
	public void TC_VP_002() throws IOException
	{
		CreatePublicVisitor("TC-VP-001");
	}
	
	
	
}
