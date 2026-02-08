package org.test.projecttest;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPom {
	
	
	//FindElement
	@CacheLookup   // Temp memory management
	@FindBy(id="email")
	private WebElement txtusername;
	
	@FindBy(id="pass")
	private WebElement txtpassword;
	
	@FindBy(xpath="//*[@name='login']")
	private WebElement loginbutton;

	public WebElement getTxtusername() {
		return txtusername;
	}

	public void setTxtusername(WebElement txtusername) {
		this.txtusername = txtusername;
	}

	public WebElement getTxtpassword() {
		return txtpassword;
	}

	public void setTxtpassword(WebElement txtpassword) {
		this.txtpassword = txtpassword;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}

	public void setLoginbutton(WebElement loginbutton) {
		this.loginbutton = loginbutton;
	}
	
	//FinElements
	//@findbys
	//@FindAll
	
	
	

}
