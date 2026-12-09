package org.pages.qa;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	private WebDriver driver;

	public CartPage(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "cartModal")
	private WebElement cartModal;
	
	@FindBy(xpath = "//a[@class='cart_quantity_delete']")
	private WebElement cartDeleteBtn;
	
	@FindBy(id = "empty_cart")
	private WebElement emptyCartMsg;
	
	@FindBy(xpath = "//a[text()='Proceed To Checkout']")
	private WebElement proceedToChkoutBtn;
	
	@FindBy(linkText = "Register / Login")
	public WebElement regLoginPop;
	
	@FindBy(xpath = "//a[@href='/payment']")
	private WebElement placeOrder;
	
	public void cartModalPop(){
		cartModal.click();
	}
	
	public void cartDeleteBtn(){
		cartDeleteBtn.click();
	}
	
	public String getEmptyCartMessage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(emptyCartMsg));
	    return emptyCartMsg.getText();
	}
	
	public void proceedToChkoutBtn(){
		proceedToChkoutBtn.click();
	}
	
	public String regLoginPop(){
		return regLoginPop.getText();
	}
	
	public WebElement getRegLoginPop() {
	    return regLoginPop;
	}
	
	public void placeOrderClick(){
		placeOrder.click();
	}

	public String getProductName(String id) {
	    return driver.findElement(By.xpath(
	        "//tr[@id='product-" + id + "']//h4/a"
	    )).getText();
	}

	public String getProductPrice(String id) {
	    return driver.findElement(By.xpath(
	        "//tr[@id='product-" + id + "']//td[@class='cart_price']/p"
	    )).getText();
	}

	public String getProductQuantity(String id) {
	    return driver.findElement(By.xpath(
	        "//tr[@id='product-" + id + "']//td[@class='cart_quantity']/button"
	    )).getText();
	}

	public String getProductTotal(String id) {
	    return driver.findElement(By.xpath(
	        "//tr[@id='product-" + id + "']//p[@class='cart_total_price']"
	    )).getText();
	}
	
	public void printProductDetails(String id) {
	    System.out.println(getProductName(id) + " | "
	        + getProductPrice(id) + " | "
	        + getProductQuantity(id) + " | "
	        + getProductTotal(id));
	}

}
