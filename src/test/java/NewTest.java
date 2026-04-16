import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;




public class NewTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:\\Users\\sgic\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	
		WebDriver driver=null;
		try {
			driver = new ChromeDriver();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println(e);
		}
		driver.manage().window().maximize();
		driver.get("https://test.serendipityretreats.com/auth/login/user");
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys("daranadarasa@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123");
		driver.findElement(By.xpath("//button")).click();
		
		
		System.out.println("login success");
	}
	
}
