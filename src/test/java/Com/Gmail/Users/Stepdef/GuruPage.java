package Com.Gmail.Users.Stepdef;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GuruPage {
	WebDriver driver;
	
	@Given("I navigates into loginpage")
     public void navigates_to_loginpage()
     {
	  driver =new ChromeDriver();
	  driver.get("https://demo.guru99.com/test/newtours/");
     }
	 @When("I enteres into {string} and {string}")
	 public void I_enteres_into(String unm,String Pwd)
	 {
	  driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(unm); 
	  driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Pwd); 
	 }
	 
	 @And("I entering the singin button")
	 public void I_entering_the_singin_button() 
	 {
		 driver.findElement(By.xpath("//input[@name='submit']")).click();	 
	 }
	 
	 @Then("Its navigates to the homepage")
	 public void Its_navigates_to_the_homepage()
	 {
	  WebElement ele = driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
	  Assert.assertEquals(ele.getText(), "Login Successfully");
	 }
	 @When("I enteres into {string}")
	 public void entering_into(String unm)
	 {
	 driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(unm);
	 }
	 @But("If wrong password {string}")
	 public void If_wrong_password(String pass)
	 {
	  driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pass); 
	 }
	 @Then("Its shows error msg")
	 public void Its_shows_error_msg()
	 {
		 WebElement ele = driver.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"));
		  Assert.assertEquals(ele.getText(), "Enter your userName and password correct");
	 }
}
