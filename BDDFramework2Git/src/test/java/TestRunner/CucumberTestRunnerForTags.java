package TestRunner;

	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;
	// tags can be smoke , regression like that
	@CucumberOptions(tags="@smoke and @regression",
			features = {"src/test/resources/FeatureWithTags"},
	glue = {"StepDefinitions"},
	plugin = {"html:target/htmlreport.html"})

	public class CucumberTestRunnerForTags extends AbstractTestNGCucumberTests {

		
		
	}

	//you can use below combination,give @perf in feature file
	//(tags="@smoke and @regression or @perf",
		//	(tags="@smoke and @regression and not @perf",

