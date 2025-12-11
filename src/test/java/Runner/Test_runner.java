package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\admin\\IdeaProjects\\Swag_labs\\src\\test\\java\\Feature\\Swag.feature",
        glue = {"Hooks","Step"},
     //   tags = "@regression",
        publish = true,
        plugin = {"pretty","html:target/cucumber-reports/SwagLabsReports.html"}

)

public class Test_runner extends AbstractTestNGCucumberTests {
}
