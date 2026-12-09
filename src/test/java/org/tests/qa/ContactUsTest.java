package org.tests.qa;

import java.io.IOException;

import org.pages.qa.ContactUsPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.qa.TestBase;

public class ContactUsTest extends TestBase {

	ContactUsPage cup;

	public ContactUsTest() throws IOException {
		super();
	}

	@BeforeMethod

	public void setup() throws IOException {
		launching();
		cup = new ContactUsPage(driver);
	}

	@Test

	public void TC003_ContactUs() throws InterruptedException {

		cup.contactUs();

		cup.inputNameSK();

		cup.inputEmailSK();

		cup.inputSubjectSK();

		cup.inputMessageSK();

		cup.inputUploadFileSK();

		cup.submitBtnClick();

		String alertMsg = driver.switchTo().alert().getText();

		Assert.assertEquals(alertMsg, "Press OK to proceed!");

		driver.switchTo().alert().accept();
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

}
