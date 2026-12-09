package org.tests.qa;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.qa.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utility.qa.ExcelReader;

import base.qa.TestBase;

public class ProductSearchTest extends TestBase {

	ProductsPage pp;

	public ProductSearchTest() throws IOException {
		super();
	}

	@BeforeMethod

	public void setup() throws IOException {
		launching();
		pp = new ProductsPage(driver);
	}

	@Test(dataProvider = "getData")

	public void TC001_Search(String CaseId, String SearchTerm, String ExpectedProduct)
			throws InterruptedException, TimeoutException {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		pp.searchNavClick();

		pp.searchProductsClick(SearchTerm);

		pp.submitSearchClick();

		String expectedURL = "https://www.automationexercise.com/products?search=" + SearchTerm.replace(" ", "%20");

		Assert.assertEquals(driver.getCurrentUrl(), expectedURL, "Products URL didn't match");
	}

	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		Object[][] obj = ExcelReader.getTestData("Search");
		return obj;
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

}
