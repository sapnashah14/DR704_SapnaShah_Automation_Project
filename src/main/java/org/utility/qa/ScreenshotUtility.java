
package org.utility.qa;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

	public static String captureScreenshot(WebDriver driver, String testName) {

		File screenshotDir = new File("screenshots");

		if (!screenshotDir.exists()) {
			screenshotDir.mkdirs();
		}

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		String dest = "screenshots/" + testName + ".png";

		try {
			FileUtils.copyFile(src, new File(dest));
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}

		return dest;
	}

}
