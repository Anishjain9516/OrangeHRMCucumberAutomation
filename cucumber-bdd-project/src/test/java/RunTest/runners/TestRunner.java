package RunTest.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//Your TestRunner class is used to execute your Cucumber feature files with TestNG.
@CucumberOptions(
    features = "src/test/features/Login.feature",  // ✅ This is correct
    glue = "step_definitions",                 // ✅ Make sure this matches the actual package name
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",
        "json:target/cucumber-report.json"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
