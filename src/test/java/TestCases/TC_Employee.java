package TestCases;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Employee;
import Utils.Date_PickerUtils;
import Utils.DropdownUtils;
import Utils.ExcelDataGettingForTestcaseID;
import Utils.File_uploadUtils;
import Utils.Validation_GettingUtils;

public class TC_Employee extends BaseTest_Web{
	

	@Test
	public void Create_Employee() throws IOException, InterruptedException
	{
		loginmethod_user();
		Employee EM=new Employee(driver);
		EM.clickEmployeeDropdown();
		EM.clickEmployee();
		EM.clickCreateEmployee_Bn();
		ExcelDataGettingForTestcaseID.loadExcel("Employee");
		List<String> Data=ExcelDataGettingForTestcaseID.getRowData("TC-EM-001");
		System.out.println(Data);
		DropdownUtils.clickAndSelectFromDropdown(driver, By.id("departmentId"), By.xpath("//div[@class=\"ant-select-item-option-content\"]"), Data.get(4));
		EM.FillOREdit_Employee(Data.get(0), Data.get(1), Data.get(2), Data.get(3));
		Date_PickerUtils.select_single_date(driver, By.id("hireDate"));
		DropdownUtils.clickAndSelectFromDropdown(driver, By.id("departmentDesignationId"), By.xpath("//div[@class=\"ant-select-item-option-content\"]"), Data.get(5));
		DropdownUtils.clickAndSelectFromDropdown(driver, By.id("departmentAccess_id"), By.xpath("//div[@class=\"ant-select-item-option-content\"]"), Data.get(6));
		File_uploadUtils.FileUpload(driver,By.xpath("//input[@type=\"file\"]"), "C:\\Users\\HP\\eclipse-workspace\\VMS_project\\Test_Data\\test.png");
		EM.Clicksubmit_Bn();
		Validation_GettingUtils.ValidationMessage(driver);
	}
	
	@Test
	public void Edit_Employee()
	{
		loginmethod_user();
		Employee EM=new Employee(driver);
		EM.clickEmployeeDropdown();
		EM.clickEmployee();
		
		
	}
	
	
}
