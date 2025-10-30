package Com.Gmail.Users.Stepdef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login2 {

	@Given("I navigates to login page")
	public void navigateToLoginPage() {
		System.out.println("Navigated to the Login Page");
	}

//  When I entered "admin1" and "pass1"
	@When("I enter {string} and {string}")
	public void i_entered_and(String unm, String pass) {
		System.out.println(unm + " " + pass);
	}
	@And("I click signin button")
	public void clickSigninButton() {
	}

	@Then("Its navigate to the HomePage")
	public void navigateToHomePage() {
	}
}
