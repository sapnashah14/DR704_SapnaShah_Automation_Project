package org.stepDefinitions.qa;

import java.io.IOException;
import java.time.Duration;

import org.hooks.qa.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.qa.CartPage;
import org.pages.qa.CheckOutPage;
import org.pages.qa.ProductsPage;
import org.pages.qa.RegistrationPage;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrderConfirmationStepDefinitions {

	static WebDriver driver;
	RegistrationPage rg;
	ProductsPage pp;
	CartPage cp;
	CheckOutPage cop;

	@When("I click on Register Login")
	public void i_click_on_register_login() throws IOException {
		driver = Hooks.driver;
		rg = new RegistrationPage(driver);
		pp = new ProductsPage(driver);
		cp = new CartPage(driver);
		cop = new CheckOutPage(driver);

		rg.regLoginBtnClick();
	}

	@When("I register a new account")
	public void i_register_a_new_account() {
		driver = Hooks.driver;

		// user signup
		rg.enterRegName();
		rg.enterRegEmail();
		rg.signUpBtnClick();

		// user more details
		rg.enterAccPass();
		rg.dobDateDropdownSelect();
		rg.dobMonthSelect();
		rg.dobYearSelect();
		rg.enterAddFirstName();
		rg.enterAddLastName();
		rg.enterAddress1();
		rg.countryDropdownSelect();
		rg.enterState();
		rg.enterCity();
		rg.enterZipCode();
		rg.enterMobNum();
		rg.createAccBtnClick();

		// Verify account creation
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(rg.getAccCreatedSuccessMsg()));

		wait.until(ExpectedConditions.elementToBeClickable(rg.getContinueBtnClick()));
		
		//rg.continueBtnClick();

	}

	@When("I complete the checkout details")
	public void i_complete_the_checkout_details() {
		driver = Hooks.driver;
		
		// view cart
				pp.viewCartClick();
				cp.proceedToChkoutBtn();
				cp.placeOrderClick();
				
	}

	@When("I place the order with dummy payment details")
	public void i_place_the_order_with_dummy_payment_details() {
		driver = Hooks.driver;
		cop.enterCardName();
		cop.enterCardNo();
		cop.enterCVC();
		cop.entercardExpiryMonth();
		cop.entercardExpiryYear();
		cop.payAndConfirmOrderBtnClick();
	}

	@Then("the order confirmation message should be displayed")
	public void the_order_confirmation_message_should_be_displayed() {
		driver = Hooks.driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		Assert.assertTrue(cop.getOrderPlacedMsgVer().isDisplayed());
		
	}

}
