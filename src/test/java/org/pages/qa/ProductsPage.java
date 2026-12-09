package org.pages.qa;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

	private WebDriver driver;

	public ProductsPage(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@href = '/products']")
	private WebElement searchNav;

	@FindBy(name = "search")
	private WebElement searchProducts;

	@FindBy(id = "submit_search")
	private WebElement submitSearch;

	@FindBy(xpath = "//a[@href = '/product_details/1']")
	private WebElement blueTop;

	@FindBy(xpath = "//a[@href = '/product_details/2']")
	private WebElement menTshirt;

	@FindBy(xpath = "//a[@href = '/product_details/3']")
	private WebElement sleevelessDress;

	@FindBy(xpath = "//div[@class='productinfo text-center']/p[1]")
	private WebElement blueTopVerify;

	@FindBy(xpath = "//div[@class='productinfo text-center']/p[2]")
	private WebElement menTshirtVerify;

	@FindBy(xpath = "//div[@class='productinfo text-center']/p[3]")
	private WebElement sleevelessDressVerify;

	@FindBy(xpath = "//a[@href = '/product_details/1']")
	private WebElement blueTopDetails;

	@FindBy(xpath = "//div[@class='features_items']//div[contains(@class,'productinfo')]/a[@data-product-id='1']")
	private WebElement blueTopAddToCart;

	@FindBy(xpath = "//div[@class='features_items']//div[contains(@class,'productinfo')]/a[@data-product-id='2']")
	private WebElement menTshirtAddToCart;

	@FindBy(xpath = "//button[text()='Continue Shopping']")
	private WebElement navContinueShopping;

	@FindBy(xpath = "//a[@href = '/view_cart']")
	private WebElement viewCart;

	@FindBy(xpath = "//tr[@id='product-1']//h4/a")
	private WebElement blueTopName;

	@FindBy(xpath = "//tr[@id='product-1']//td[@class='cart_price']/p")
	private WebElement blueTopPrice;

	@FindBy(xpath = "//tr[@id='product-1']//td[@class='cart_quantity']/button")
	private WebElement blueTopQuantity;

	@FindBy(xpath = "//tr[@id='product-1']//p[@class='cart_total_price']")
	private WebElement blueTopTotal;

	public void blueTopDetailsClick() {
		blueTopDetails.click();
	}

	public void blueTopClick() {
		blueTop.click();
	}

	public void menTshirtClick() {
		menTshirt.click();
	}

	public void sleevelessDressClick() {
		sleevelessDress.click();
	}

	public void blueTopAddToCartClick() {
		blueTopAddToCart.click();
	}

	public void menTshirtAddToCartClick() {
		menTshirtAddToCart.click();
	}

	public void navContinueShoppingClick() {
		navContinueShopping.click();
	}

	public void viewCartClick() {
		viewCart.click();
	}

	public void searchNavClick() {
		searchNav.click();
	}

	public void searchProductsClick(String searchTerm) {

		WebElement searchBox = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));

		searchBox.clear();
		searchBox.sendKeys(searchTerm);
	}

	public void submitSearchClick() {
		submitSearch.click();

	}

	public String getSearchedProductName(String expectedProduct) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[contains(@class,'productinfo')]//p[contains(normalize-space(.),'" + expectedProduct + "')]")));

		return product.getText();
	}
}
