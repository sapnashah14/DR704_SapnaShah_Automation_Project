package org.stepDefinitions.qa;

import java.io.IOException;
import java.time.Duration;

import org.hooks.qa.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.qa.CartPage;
import org.pages.qa.ProductsDetailPage;
import org.pages.qa.ProductsPage;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartStepDefinitions {

	static WebDriver driver;
	
	ProductsPage pp;
	ProductsDetailPage pdp;
	CartPage cp;

	@Given("I am on Automation Exercise website home page")
	public void i_am_on_automation_exercise_website_home_page() throws IOException {
		driver = Hooks.driver;
		
		pp = new ProductsPage(driver);
	    pdp = new ProductsDetailPage(driver);
	    cp = new CartPage(driver);
	    
	    driver.get(Hooks.prop.getProperty("URL"));
	}

	@When("I open Blue Top product details page")
	public void i_open_blue_top_product_details_page() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		pp.blueTopDetailsClick();
	}

	@When("I set the quantity to {int} and add it to cart")
	public void i_set_the_quantity_to_and_add_it_to_cart(Integer int1) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		pdp.quantityField(int1);
		pdp.addToCartBtn();
		
	}

	@When("I navigate to the cart page")
	public void i_navigate_to_the_cart_page() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		pp.navContinueShoppingClick();
		pp.viewCartClick();
		
	}

	@Then("I should see Blue Top with quantity {int} in the cart")
	public void i_should_see_blue_top_with_quantity_in_the_cart(Integer int1) {
		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Page title: " + driver.getTitle());
		System.out.println("Page text: " + driver.findElement(By.tagName("body")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//tr[@id='product-1']//h4/a")).getText(), "Blue Top");
		Assert.assertEquals(driver.findElement(By.xpath("//td[@class='cart_quantity']/button")).getText(), String.valueOf(int1));
	}

}
