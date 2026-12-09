package org.pages.qa;

import java.util.UUID;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {

	private WebDriver driver;

	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Register / Login")
	private WebElement regLoginBtn;

	@FindBy(name = "name")
	private WebElement regName;

	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement regEmail;

	@FindBy(xpath = "//button[text()='Signup']")
	private WebElement signUpBtn;

	@FindBy(xpath = "//input[@data-qa='password']")
	private WebElement accPass;

	@FindBy(id = "days")
	private WebElement dobDate;

	@FindBy(id = "months")
	private WebElement dobMonth;

	@FindBy(id = "years")
	private WebElement dobYear;

	@FindBy(id = "first_name")
	private WebElement addFirstName;

	@FindBy(id = "last_name")
	private WebElement addLastName;

	@FindBy(id = "address1")
	private WebElement address1;

	@FindBy(id = "country")
	private WebElement country;

	@FindBy(id = "state")
	private WebElement state;

	@FindBy(id = "city")
	private WebElement city;

	@FindBy(id = "zipcode")
	private WebElement zipCode;

	@FindBy(id = "mobile_number")
	private WebElement mobNum;

	@FindBy(xpath = "//button[text()='Create Account']")
	private WebElement createAccBtn;

	@FindBy(xpath = "//b[text()='Account Created!']")
	private WebElement accCreatedSuccessMsg;

	@FindBy(xpath = "//a[text()='Continue']")
	private WebElement continueBtn; // redirect user to the home page

	public void regLoginBtnClick() {
		regLoginBtn.click();
	}
	
	public void enterRegName() {
		regName.sendKeys("Riya Sharma");
	}
	
	public void enterRegEmail() {
		String email = "riya" + UUID.randomUUID().toString().substring(0, 8) + "@gmail.com";
		regEmail.sendKeys(email);
	}
		
	public void signUpBtnClick() {
		signUpBtn.click();
	}
	
	public void enterAccPass() {
		accPass.sendKeys("pass@123");
	}
	
	public void dobDateDropdownSelect() {
		Select select = new Select(dobDate);
				select.selectByVisibleText("23");
	}
	
	public void dobMonthSelect() {
		Select select = new Select(dobMonth);
		select.selectByVisibleText("March");
	}
	
	public void dobYearSelect() {
		Select select = new Select(dobYear);
		select.selectByVisibleText("2002");
	}
	
	public void enterAddFirstName() {
		addFirstName.sendKeys("Riya");
	}
	
	public void enterAddLastName() {
		addLastName.sendKeys("Sharma");
	}
	
	public void enterAddress1() {
		address1.sendKeys("Dadar East");
	}
	
	public void countryDropdownSelect() {
	    Select select = new Select(country);
	    select.selectByVisibleText("India");
	}
	
	public void enterState() {
		state.sendKeys("Maharashtra");
	}
	
	public void enterCity() {
		city.sendKeys("Mumbai");
	}
	
	public void enterZipCode() {
		zipCode.sendKeys("400786");
	}
	
	public void enterMobNum() {
		mobNum.sendKeys("9876543210");
	}
	
	public void createAccBtnClick() {
		createAccBtn.click();
	}
	
	public WebElement getAccCreatedSuccessMsg() {
		return accCreatedSuccessMsg;
	}
	
	public void continueBtnClick() {
		continueBtn.click();
	}
	
	public WebElement getContinueBtnClick() {
		return continueBtn;
	}

}
