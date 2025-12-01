package cucumberOptions;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.annotation.JsonValueInstantiator;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features",

		glue = "stepDefinitions",
		monochrome = true ,
		tags= ("@Admin or @User")
		)

public class TestNGRunner extends AbstractTestNGCucumberTests{

}
