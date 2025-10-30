package Com.Gmail.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(
		features = ".\\src\\test\\java\\Com\\Gmail\\Users\\Feature\\logintable.feature",
        glue = "Com.Gmail.Users.Stepdef",
        		  plugin = {"pretty","html:Reports/cucumber-reports.html"}
		)

public class Runner2 extends AbstractTestNGCucumberTests{

}
