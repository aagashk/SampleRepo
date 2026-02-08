package org.test.projecttest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Sample extends BaseClass {

	public static void main(String[] args)  {
		
		browserLaunch("chrome");
		urllaunch("https://www.facebook.com/");
		Maxwindow();
		implicitWait(3);
		String a = getcurrenturl();
		System.out.println(a);
		
		
		WebElement creatbutton = driver.findElement(By.xpath("(//*[@role=\"button\"])[2]")); 
		creatbutton.click();
		
		implicitWait(3);
		
		CreateAccountPom c = new CreateAccountPom();
		c.getFirstName().sendKeys("Aagash");
		sendkeys(c.getLastName(), "Kutty");
		WebElement day = c.getBirthDay();
		selectbyindex(day, 9);
		WebElement Month = c.getBirthMonth();
		selectbyindex(Month, 4);
		WebElement Year = c.getBirthYear();
		selectbyindex(Year, 0);
		
		actionclick(c.getGenderMale());
		sendkeys(c.getPassword(), "Password");
		actionclick(c.getSignUpButton());
		
		
		
		
		
		
		
		
		
		

	}

}
