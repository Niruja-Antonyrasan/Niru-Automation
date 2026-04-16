package TestCases;

import org.testng.annotations.Test;
import java.io.IOException;

import org.testng.annotations.DataProvider;

import BaseTest.BaseTest_Web;
import Page.Signin_Page;
import Utils.ExcelUtils2D;

public class TC_Login extends BaseTest_Web{

	@DataProvider(name = "logindata")
	public Object[][] provideExcelData() throws IOException {
	    String path = System.getProperty("user.dir") + "/Test_Data/TestData.xlsx";
	    return ExcelUtils2D.getSheetData(path, "Sheet1");
	}
	
	@Test
	public void TC_SI_001() 
	{
		try {
		login();
		Signin_Page login=new Signin_Page(driver);
		login.Email_fd_displayed();
		login.Email_fd_enabled();
		}
		catch(Exception e)
		{}
		
	}
	
	@Test
	public void TC_SI_002() 
	{
		try {
		login();
		Signin_Page login=new Signin_Page(driver);
		login.Password_fd_displayed();
		login.Password_fd_enabled();
		}
		catch(Exception e)
		{
		}
	}
	
	@Test(dataProvider = "logindata")
	public void login_test1(String username,String password)
	{
		try {
		login();
		Signin_Page login=new Signin_Page(driver);
		login.Login(username, password);
		}
		catch(Exception e) {
		}
		
	}
	
	@Test
	public void TC_SI_003() throws InterruptedException
	{
		login();
		Signin_Page login=new Signin_Page(driver);
		login.Login("", "");
		Thread.sleep(2000);
		System.out.println(login.validationgetting_email());
		System.out.println(login.validationgetting_password());
	}
	
}
