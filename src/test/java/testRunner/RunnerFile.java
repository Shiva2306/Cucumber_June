package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"C:\\Users\\shiva\\eclipse-workspace1\\Cucumber_June\\features\\login.feature"},
glue = {"stepDefinition"},
plugin = {"pretty", "html:target/cucumber-reports"},
monochrome = true,
dryRun=false, //It will chk if automation scripts are written correctly or not
publish = true)


public class RunnerFile extends AbstractTestNGCucumberTests{

}
