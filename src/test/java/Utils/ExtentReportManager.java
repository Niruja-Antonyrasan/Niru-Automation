package Utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener// we have to implement these methods in order to our purpose
{
	
	public ExtentSparkReporter sparkreporter; //FOR UI of report
	public ExtentReports extent; //populate common info on the report
	public ExtentTest test; //creating test case entries in the report and update status of the test methods
	
	@Override
	public void onStart(ITestContext context)
	{
		sparkreporter=new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myreport.html");// specify the location of the report
		sparkreporter.config().setDocumentTitle("Automation ");
		sparkreporter.config().setReportName("VMS_project report");
		sparkreporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkreporter);// this will connect extent with spark reporter
		
		
		extent.setSystemInfo("computer name", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester name", "Kanistan");
		extent.setSystemInfo("OS", "windows11");
		extent.setSystemInfo("Browser name", "chrome");
		
		
	}
	
	
	@Override
	public void onTestSuccess(ITestResult result)//variable results contains passed test details
	{
		test=extent.createTest(result.getName());// creating the new entry in the report
		test.log(Status.PASS, "test case passed is: "+result.getName());//update status
	}
	
	@Override
	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getName());// creating the new entry in the report
		test.log(Status.FAIL, "test case failed is: "+result.getName());//update status
		test.log(Status.FAIL, "test case failed cause is: "+ result.getThrowable());// this will capture the error message
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());// creating the new entry in the report
		test.log(Status.SKIP, "test case skipped is: "+result.getName());//update status
	}
	
	@Override
	public void onFinish(ITestContext context)//this is must and will update all the details of above ones
	{
		extent.flush();
	}

}
