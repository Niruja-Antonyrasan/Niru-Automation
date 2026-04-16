package Utils;

import org.testng.Assert;

public class AssertclassUtil {

	
	
	public static void comparationofresult(String current,String expected)
	{
		Assert.assertEquals(current, expected);
	}
	
	
}
