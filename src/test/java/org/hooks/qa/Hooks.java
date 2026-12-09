package org.hooks.qa;

import java.io.IOException;
import org.utility.qa.ScreenshotUtility;
import base.qa.TestBase;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;

public class Hooks extends TestBase{

	public Hooks() throws IOException {
		super();
	}

	@Before
	public void setup() {
		launching();
		System.out.println("Browser launched");
	}

	@After
	public void teardown(Scenario scenario) throws IOException {

		if (scenario.isFailed() && driver != null) {
	        String path = ScreenshotUtility.captureScreenshot(driver, scenario.getName());
	        scenario.attach(
	            java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(path)),
	            "image/png", "Failure Screenshot");
	    }

	    if (driver != null) {
	        driver.quit();
	        driver = null;
	    }
	}
}

