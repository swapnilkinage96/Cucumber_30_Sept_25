package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
//        features = "src/main/resources/features/Login.feature",
//        // glue = "C:/Users/Dell/IdeaProjects/Cucumber_30_sept_25/src/main/java/steps"

        features = "src/main/resources/features/Login.feature",
        glue = "steps",
        plugin = {"pretty","html:target/cucumber-report.html"},
        tags= "not @smoke"
      // monochrome = false,
        //dryRun = false

)


public class TestRunner {
}

