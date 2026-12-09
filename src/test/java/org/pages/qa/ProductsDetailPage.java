package org.pages.qa;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsDetailPage {

	private WebDriver driver;

	public ProductsDetailPage(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "quantity")
	private WebElement quantityField;
	
	@FindBy(xpath = "//button[@class='btn btn-default cart']")
	private WebElement addToCartBtn;
	
	@FindBy(xpath = "//div[@class='product-information']/h2")
	private WebElement blueTopName;
	
	@FindBy(xpath = "//span[text()='Rs. 500']")
	private WebElement blueTopPrice;
	
	@FindBy(xpath = "//p[./b[text()='Availability:']]")
	private WebElement blueTopAvailability;
	
	public void quantityField(int I){
		quantityField.clear();
		quantityField.sendKeys("2");
	}
	
	public void addToCartBtn(){
		addToCartBtn.click();
	}
	
	public String getBlueTopName() {
	    return blueTopName.getText();
	}
	
	public String getBlueTopPrice() {
	    return blueTopPrice.getText();
	}
	
	public String getBlueTopAvailability() {
	    return blueTopAvailability.getText();
	}
	
}
