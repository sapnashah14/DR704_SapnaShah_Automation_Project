package org.pages.qa;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {

	private WebDriver driver;

	public ContactUsPage(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@href = '/contact_us']")
	private WebElement contactUs;

	@FindBy(name = "name")
	private WebElement inputName;

	@FindBy(name = "email")
	private WebElement inputEmail;

	@FindBy(name = "subject")
	private WebElement inputSubject;

	@FindBy(name = "message")
	private WebElement inputMessage;

	@FindBy(name = "upload_file")
	private WebElement inputUploadFile;
	
	@FindBy(name = "submit")
	private WebElement submitBtn;
	
	public void contactUs() {
		contactUs.click();
	}

	public void inputNameSK() {
		inputName.sendKeys("Riya Sharma");
	}

	public void inputEmailSK() {
		inputEmail.sendKeys("riyasharma@gmail.com");
	}

	public void inputSubjectSK() {
		inputSubject.sendKeys("Automation Practice Project");
	}

	public void inputMessageSK() {
		inputMessage.sendKeys("I am a Test Engineer");
	}
	
	public void inputUploadFileSK() {
	    String filePath = System.getProperty("user.dir") + "\\AutomationExercise.txt";
	    inputUploadFile.sendKeys(filePath);
	}
	
	public void submitBtnClick() {
		submitBtn.click();
	}

}
