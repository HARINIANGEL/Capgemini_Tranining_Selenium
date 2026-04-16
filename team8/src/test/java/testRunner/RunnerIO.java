package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src\\test\\java\\featureFile\\Flight.feature"},
glue = "stepdefinition" ,dryRun = false)
public class RunnerIO extends AbstractTestNGCucumberTests {

}
