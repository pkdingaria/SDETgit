package TestRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Feature",
    glue = "StepDefinitions",
    plugin = {
        "pretty",
        "summary",
        "html:target/cucumber-report.html"
    }
)
public class RunTest extends AbstractTestNGCucumberTests {
}