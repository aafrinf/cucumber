package testrunner4;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;
@CucumberOptions(
		features = {"src/test/java/features"},
		dryRun  = !true,
		glue = {"stepdefinitions","hooks"},
		snippets = SnippetType.CAMELCASE,
				 plugin = {
					        "pretty",
					        "html:target/cucumber-reports/html-report.html",        // ✅ HTML report
					        "json:target/cucumber-reports/json-report.json",        // ✅ JSON report
					        "junit:target/cucumber-reports/junit-report.xml"        // ✅ JUnit report
					    },
		tags = "@smoke and @sanity",
		monochrome = true
		)
public class test4 extends AbstractTestNGCucumberTests {

}
