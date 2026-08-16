package Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(
        features = "src/test/resources/features/WebDriverLogin.feature",
        glue = "stepDefinitions",
        tags ="@LoginPage",
        plugin = {"pretty", "html:target/cucumber" ,"json:target/cucumber.json"}
)

public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
