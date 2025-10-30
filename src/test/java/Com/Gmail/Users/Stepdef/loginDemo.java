package Com.Gmail.Users.Stepdef;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class loginDemo {
	@Given("I navigate to login page")
	public void i_navigate_to_login_page() {
		System.out.println("Page opened...");
	}

	@And("I entered username and password")
	public void i_entered_username_and_password() {
		System.out.println("Correct credentials....");
	}
	
	@And("I clicked signin button")
	public void i_clicked_signin_button() {
		System.out.println("singinButton clicked");
	}
	@Then("Itas navigated to the Homepage")
	public void itas_navigated_to_the_home_page() {
		System.out.println("successfull home page lanuch");
	}
	@And("I entered correct username")
	public void I_entered_correct_username() {
		System.out.println("correct Unm entered");
	}
	@But("Invalid pwd")
	public void Invalid_pwd() {
		System.out.println("Wrong Pwd Entered");
	}

	@Then("Its navigated to the error msg")
	public void itas_navigated_to_the_error_msg() {
		System.out.println("Login Failed..");
	}

}
