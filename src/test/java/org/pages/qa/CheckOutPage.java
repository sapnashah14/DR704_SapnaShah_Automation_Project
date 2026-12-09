package org.pages.qa;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
	
	private WebDriver driver;

	public CheckOutPage(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "name_on_card")
	private WebElement cardName;
	
	@FindBy(name = "card_number")
	private WebElement cardNo;
	
	@FindBy(name = "cvc")
	private WebElement cvc;
	
	@FindBy(name = "expiry_month")
	private WebElement cardExpiryMonth;
	
	@FindBy(name = "expiry_year")
	private WebElement cardExpiryYear;
	
	@FindBy(id = "submit")
	private WebElement payAndConfirmOrderBtn;
	
	@FindBy(xpath = "//h2[@data-qa='order-placed']")
	private WebElement orderPlacedMsg;
	
	public void enterCardName(){
		cardName.sendKeys("Riya Sharma");
	}
	
	public void enterCardNo(){
		cardNo.sendKeys("7890");
	}
	
	public void enterCVC(){
		cvc.sendKeys("123");
	}
	
	public void entercardExpiryMonth(){
		cardExpiryMonth.sendKeys("07");
	}
	
	public void entercardExpiryYear(){
		cardExpiryYear.sendKeys("2028");
	}
	
	public void payAndConfirmOrderBtnClick(){
		payAndConfirmOrderBtn.click();
	}
	
	public String orderPlacedMsgVer(){
		return orderPlacedMsg.getText();
	}
	
	public WebElement getOrderPlacedMsgVer(){
		return orderPlacedMsg;
	}
	
	
	
	
	
	
	
}


