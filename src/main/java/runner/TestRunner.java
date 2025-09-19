package runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/featurefile",
		glue = {"steps.definition"},
		plugin = {"pretty","html:target/reports-html"},
//		tags="@smoke",
		dryRun=true,
		monochrome=true,
		publish=true)

public class TestRunner extends AbstractTestNGCucumberTests{
	@Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }	
	

}
