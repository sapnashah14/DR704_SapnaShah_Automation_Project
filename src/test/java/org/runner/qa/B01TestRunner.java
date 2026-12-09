package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:Automation.feature",
		glue = {"org.stepDefinitions.qa", "org.hooks.qa"},
		tags = "@smoke",
		plugin = {"pretty", "html:target/B01TC-report.html"}
			)

public class B01TestRunner extends AbstractTestNGCucumberTests {

}