package org.test.projecttest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccountPom extends BaseClass {
	
	
	//With PageFactory
	public CreateAccountPom() {
		PageFactory.initElements(driver, this);  //Constructor
	}
//	WebDriver driver;
//	
//	public CreateAccountPom(WebDriver driver) {
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
//	}
//	
	
	@FindBy(xpath="//*[@name = 'firstname']")
	private WebElement FirstName;
	
	@FindBy(xpath="//*[@name = 'lastname']")   //Encapsulation
	private WebElement LastName;
	
	@FindBy(xpath="//*[@name = 'birthday_day']")
	private WebElement BirthDay;
	
	@FindBy(xpath="//*[@name = 'birthday_month']")
	private WebElement BirthMonth;
	
	@FindBy(xpath="//*[@name = 'birthday_year']")
	private WebElement BirthYear;
	
	@FindBy(xpath = "//*[text()= 'Female']")
	private WebElement GenderFemale;
	
	public WebElement getFirstName() {
		return FirstName;
	}

	public void setFirstName(WebElement firstName) {
		FirstName = firstName;
	}

	public WebElement getLastName() {
		return LastName;
	}

	public void setLastName(WebElement lastName) {
		LastName = lastName;
	}

	public WebElement getBirthDay() {
		return BirthDay;
	}

	public void setBirthDay(WebElement birthDay) {
		BirthDay = birthDay;
	}

	public WebElement getBirthMonth() {
		return BirthMonth;
	}

	public void setBirthMonth(WebElement birthMonth) {
		BirthMonth = birthMonth;
	}

	public WebElement getBirthYear() {
		return BirthYear;
	}

	public void setBirthYear(WebElement birthYear) {
		BirthYear = birthYear;
	}

	public WebElement getGenderFemale() {
		return GenderFemale;
	}

	public void setGenderFemale(WebElement genderFemale) {
		GenderFemale = genderFemale;
	}

	public WebElement getGenderMale() {
		return GenderMale;
	}

	public void setGenderMale(WebElement genderMale) {
		GenderMale = genderMale;
	}

	public WebElement getGenderCustom() {
		return GenderCustom;
	}

	public void setGenderCustom(WebElement genderCustom) {
		GenderCustom = genderCustom;
	}

	public WebElement getPassword() {
		return Password;
	}

	public void setPassword(WebElement password) {
		Password = password;
	}

	public WebElement getSignUpButton() {
		return SignUpButton;
	}

	public void setSignUpButton(WebElement signUpButton) {
		SignUpButton = signUpButton;
	}

	@FindBy(xpath = "//*[text()= 'Male']")
	private WebElement GenderMale;
	
	@FindBy(xpath = "//*[text()= 'Custom']")
	private WebElement GenderCustom;
	
	@FindBy(xpath="//*[@name='reg_passwd__']")
	private WebElement Password;
	
	@FindBy(xpath ="(//*[text()='Sign up'])[1]")
	private WebElement SignUpButton;
			


	
	
	

}
