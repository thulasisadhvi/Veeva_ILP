package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "/Users/thulasisadhvichodapuneedi/IdeaProjects/veeva/seleniumWithCucumber/src/test/java/Feature/products.feature",
        glue = "stepDefinitions",
        dryRun = true,
        plugin = {"pretty"}
)
public class TestRunner {
}