package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class File_uploadUtils {

	
	public static void FileUpload(WebDriver driver,By Fileupload,String Filepath)
	{
		driver.findElement(Fileupload).sendKeys(Filepath);
	}
	
	
	
}
