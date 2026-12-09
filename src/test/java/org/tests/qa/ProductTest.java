package org.tests.qa;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.qa.ProductsDetailPage;
import org.pages.qa.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.qa.TestBase;

public class ProductTest extends TestBase {

	ProductsPage pp;

	public ProductTest() throws IOException {
		super();
	}

	@BeforeMethod

	public void setup() throws IOException {
		launching();
		pp = new ProductsPage(driver);
	}

	@Test

	public void TC002_BlueTop() throws InterruptedException, IOException {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		pp.searchNavClick();
		
		Thread.sleep(2000);
		pp.blueTopClick();

		ProductsDetailPage pdp = new ProductsDetailPage(driver);
		
		Assert.assertEquals(pdp.getBlueTopName(), "Blue Top");

		Assert.assertEquals(pdp.getBlueTopPrice(), "Rs. 500");

		Assert.assertTrue(pdp.getBlueTopAvailability().contains("In Stock"));

		System.out.println("Product Name: " + pdp.getBlueTopName());

		System.out.println("Product Price: " + pdp.getBlueTopPrice());

		System.out.println("Product Availability: " + pdp.getBlueTopAvailability());
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

}
