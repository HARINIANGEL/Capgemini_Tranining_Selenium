package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src\\test\\java\\stepdefinition\\Scenario_1_Test.java"},
glue = "stepdefinition",dryRun = false)
public class RunnerIo extends AbstractTestNGCucumberTests{

}
