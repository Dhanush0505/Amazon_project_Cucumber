package Runner;

import org.testng.annotations.Listeners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Listeners({ListenersClass.class})
@CucumberOptions(features = { "C:\\Users\\dhanush.b\\eclipse-workspace\\amazon_miniproject_TR16\\Feature\\feature1.feature", "C:\\Users\\dhanush.b\\eclipse-workspace\\amazon_miniproject_TR16\\Feature\\feature2.feature"},
                             glue = {"stepdef"},
                             plugin = {"pretty","html:target/htmlreports/report.html"},
                             tags = "@tag1"
                )
 
 
public class runnerclass1 extends AbstractTestNGCucumberTests {
	
}