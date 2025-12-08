package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.annotation.JsonValueInstantiator;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features",

		glue = "stepDefinitions", monochrome = false,dryRun = false, plugin = { "pretty", "json:target/cucumber.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","rerun:target/failed.txt" })

public class TestNGtestRunner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}

}
