package BaseTest;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import config.ConfigReader;

public class BaseTest_Web {

	protected WebDriver driver;
	public Logger logger;
	String url = ConfigReader.get("baseURL");
	
	
	@BeforeClass
	public void setup() {
		String browser = ConfigReader.get("browser");
		if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();  
        } else {
            throw new RuntimeException("Unsupported browser: " + browser);
        }
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterClass
	public void teardown() {
		if (driver!=null)
			driver.quit();
	}

	public void signin() {
		driver.get(url + "/invicta/org/10/home");
	}
	
	public void login() {
		driver.get(url + "/signin");
	}
 
	public void loginmethod_admin() {
		driver.get(url + "/signin");
		driver.findElement(By.id("email")).sendKeys("admin@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	public void loginmethod_user() {
		driver.get(url + "/signin");
		driver.findElement(By.id("email")).sendKeys("kanijegatheesar9@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("12nyaq3ZIG");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	public void waitForElement(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// for random generated number and alphabetic
	public String randomstring() {
		String generatedstring = RandomStringUtils.randomAlphabetic(3);
		return generatedstring;
	}

	public String randomnumber() {
		String generatednumber = RandomStringUtils.randomNumeric(10);
		return generatednumber;
	}

	public String randomalphanumber() {
		String generatedstring = RandomStringUtils.randomAlphabetic(3);
		String generatednumber = RandomStringUtils.randomNumeric(3);
		return (generatedstring + "@" + generatednumber);
	}

	public String randomEmail() {
		String generatedstring = RandomStringUtils.randomAlphabetic(3);
		return (generatedstring + "@" + "gmail.com");
	}
}
