package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Loginpage;

public class LoginStepFile {
	
	WebDriver driver;
	Loginpage lp;

@Given("I am on the OrangeHRM login page")
public void i_am_on_the_orange_hrm_login_page() throws InterruptedException {
	
	    driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
    
}

@When("I have entered a valid username and password")
public void i_have_entered_a_valid_username_and_password() throws InterruptedException {
	
	 lp = new Loginpage(driver);
	lp.username("Admin");
	lp.password("admin123");
	Thread.sleep(5000);

	
   
}

@And("I click on the login button")
public void i_click_on_the_login_button() throws InterruptedException {

lp.clbtn();
	Thread.sleep(5000);

   
}

@Then("I should be logged in successfully")
public void i_should_be_logged_in_successfully() throws InterruptedException {
	
	Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	Thread.sleep(5000);

	driver.close();
   
}



}
