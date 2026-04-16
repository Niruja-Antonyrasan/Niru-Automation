package BaseTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


import org.openqa.selenium.remote.DesiredCapabilities;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class BaseTest_Mobile {

	public AppiumDriver driver;

	@SuppressWarnings("deprecation")
	@BeforeTest
	public void setUp() throws MalformedURLException {

		DesiredCapabilities caps = new DesiredCapabilities();

		caps.setCapability("platformName", "Android");
	    caps.setCapability("deviceName", "emulator-5554");
	    
	    
	    driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    //niruja
	    
	}

	
	@AfterTest
	public void tearDown() {

		if (driver != null)
			driver.quit();

	}

}
