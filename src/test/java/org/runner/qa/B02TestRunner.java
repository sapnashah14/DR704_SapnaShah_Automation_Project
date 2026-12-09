package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:B02RemoveFromCart.feature",
		glue = {"org.stepDefinitions.qa", "org.hooks.qa"},
		plugin = {"pretty", "html:target/B02TC-report.html"}
			)

public class B02TestRunner extends AbstractTestNGCucumberTests {

}