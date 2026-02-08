package org.test.projecttest;

import java.util.Date;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.netty.util.concurrent.ThreadPerTaskExecutor;
import junit.framework.Assert;

public class FaceBook extends BaseClass {
	
	static WebDriver driver;
	
	@BeforeClass
	public static void beforeclass() {
		driver = new ChromeDriver();
		Maxwindow();
		implicitWait(2);
		System.out.println("BeforeClas....");	
	}
	@Before
	public void before() {
	     urllaunch("https://www.facebook.com/");
	     Date d = new Date();
	     System.out.println("Before....."+ d);
	     
	}
    @Test
    public void test() {
		LoginPom lp = new LoginPom();
		
		
		//Hard Assert
		Assert.assertTrue(driver.getTitle().contains("FaceBook"));
		
		String currentUrl = driver.getCurrentUrl();
		Assert.assertFalse("Verify the URL",currentUrl.equals("Facebook"));
		
		sendkeys(lp.getTxtusername(), ExcelData("Samplefile", "Sheet1", 0, 3));
		
		Assert.assertEquals("Verify the username","Username", lp.getTxtusername().getAttribute("value"));
		
		
		
	
	}

}
