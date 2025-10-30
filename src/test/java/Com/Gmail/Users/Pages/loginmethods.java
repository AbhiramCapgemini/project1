package Com.Gmail.Users.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;



public class loginmethods 
{
	private WebDriver driver;
	private ExtentTest test;
	public loginmethods(WebDriver driver,ExtentTest test) {
	    this.driver = driver;
        this.test = test;
	}
//	public void login() {
//	   driver = new ChromeDriver();
//	   driver.get("https://demo.guru99.com/test/newtours/");
//	}
	@FindBy(id = "nameState")
	private WebElement username;
	
	@FindBy(id = "state")
	private WebElement password;
	
	@FindBy(id = "Gender_0")
	private WebElement submit;
	
	public void enterdetails(String s1,String s2) {
		 driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(s1);
  		 driver.findElement(By.xpath("//input[@name='password']")).sendKeys(s2);
	}
	
	public void sigin() {
		driver.findElement(By.xpath("//input[@name='submit']")).click();
	}
	
	public void navigation(String s1) {
		if(s1.equals("Login Successfully")) {
	          WebElement ele=driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
	          Assert.assertEquals(ele.getText(),"Login Successfully");
		} else if(s1.equals("Enter your userName and password correct")) {
			   WebElement ele1=driver.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"));
			   Assert.assertEquals(ele1.getText(), "Enter your userName and password correct");
		}
	}
}
