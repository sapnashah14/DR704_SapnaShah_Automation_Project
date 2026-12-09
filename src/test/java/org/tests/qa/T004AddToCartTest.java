package org.tests.qa;

import java.io.IOException;

import org.pages.qa.CartPage;
import org.pages.qa.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.qa.TestBase;

public class T004AddToCartTest extends TestBase {
	ProductsPage pp;
	CartPage cp;

	public T004AddToCartTest() throws IOException {
		super();

	}

	@BeforeMethod
	public void setup() throws IOException {
		launching();
		pp = new ProductsPage(driver);
		cp = new CartPage(driver);
	}

	@Test
	public void TC004_AddToCart() {

		pp.blueTopAddToCartClick();
		pp.navContinueShoppingClick();
		pp.menTshirtAddToCartClick();
		pp.navContinueShoppingClick();
		pp.viewCartClick();

		Assert.assertEquals(cp.getProductName("1"), "Blue Top");
		Assert.assertEquals(cp.getProductPrice("1"), "Rs. 500");
		Assert.assertEquals(cp.getProductQuantity("1"), "1");
		Assert.assertEquals(cp.getProductTotal("1"), "Rs. 500");

		Assert.assertEquals(cp.getProductName("2"), "Men Tshirt");
		Assert.assertEquals(cp.getProductPrice("2"), "Rs. 400");
		Assert.assertEquals(cp.getProductQuantity("2"), "1");
		Assert.assertEquals(cp.getProductTotal("2"), "Rs. 400");

		cp.printProductDetails("1");
		cp.printProductDetails("2");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

}
