package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= {".//Features/RegistrationDataDriven.feature"},
glue="stepDefinations",
monochrome = true,
plugin = {
    "pretty",
    // ✅ This adapter reads extent.properties automatically
    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
}
)
//features= {".//Features/Login.feature"},)
public class TestRun {

}
