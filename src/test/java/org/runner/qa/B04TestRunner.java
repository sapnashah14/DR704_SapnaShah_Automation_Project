package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:OrderConfirmation.feature",
		glue = {"org.stepDefinitions.qa", "org.hooks.qa"},
		plugin = {"pretty", "html:target/B04TC-report.html"}
			)

public class B04TestRunner extends AbstractTestNGCucumberTests {

}