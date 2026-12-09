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
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GuestCheckoutStepDefinitions {

	static WebDriver driver;
	CartPage cp;

	@When("I click on the checkout button")
	public void i_click_on_the_checkout_button() throws IOException {

		driver = Hooks.driver;
		cp = new CartPage(driver);
		
		cp.proceedToChkoutBtn();
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Proceed To Checkout']"))).click();
		
		
	}

	@Then("the Register \\/ Login prompt should be displayed")
	public void the_register_login_prompt_should_be_displayed() {
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(cp.regLoginPop));
	
	String actualText = cp.regLoginPop();
	Assert.assertEquals(actualText, "Register / Login","Register / Login prompt is not displayed" );
	
	Assert.assertTrue(cp.regLoginPop.isDisplayed());
	
	}

}
