package runner;
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import pages.Baseclass;

@CucumberOptions(
		
		// for feature need to mention the entire path of the feature file , for glue package name is enough , monochrome keeps logs clean , publish results from the console url will be 
		//console
	    features = "src/main/java/feature/", 
	    glue = { "step","hooks" },
	    monochrome = true,
	    publish = true,
	    dryRun = false,	  
	    plugin = {
	    			    "pretty",
	    			    "html:target/cucumber-html-report.html",
	    			    "json:target/cucumber.json"
	    			}
	    )

public class Runner extends AbstractTestNGCucumberTests { 
	
	@DataProvider(parallel = true)
	@Override
	public Object[][] scenarios() {
	    return super.scenarios();
	}

}