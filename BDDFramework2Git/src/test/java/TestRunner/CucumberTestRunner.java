package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
// tags can be smoke , regression like that
@CucumberOptions(tags="", features = {"src/test/resources/Features"},
glue = {"StepDefinitions"},
plugin = {"html:target/htmlreport.html"})

public class CucumberTestRunner extends AbstractTestNGCucumberTests {

	
	
}
